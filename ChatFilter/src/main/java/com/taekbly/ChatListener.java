package com.taekbly.chatfilter;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ChatListener implements Listener {

    private final ChatFilter plugin;
    private List<String> swearWords;
    private List<String> adDomains;

    public ChatListener(ChatFilter plugin) {
        this.plugin = plugin;
        reloadLists();
    }

    public void reloadLists() {
        this.swearWords = plugin.getConfig().getStringList("swear-words");
        this.adDomains = plugin.getConfig().getStringList("ad-domains");
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String originalMessage = event.getMessage();

        // 우회 방지 전처리 (공백, 숫자, 특수문자 제거)
        String normalizedMessage = originalMessage.replaceAll("[\\s\\d\\p{Punct}]", "").toLowerCase();

        // 1. 광고성 채팅 체크
        for (String domain : adDomains) {
            if (originalMessage.toLowerCase().contains(domain) || normalizedMessage.contains(domain)) {
                event.setCancelled(true);

                // 플러그인 폴더 내 logs.txt 에 저장
                logToFile("광고/KICK", String.format("유저: %s | 도메인: %s | 원본: %s",
                        player.getName(), domain, originalMessage));

                // 기존 콘솔창 백업 로그
                plugin.getLogger().warning(String.format("[광고 차단/KICK] 유저: %s | 원본: %s", player.getName(), originalMessage));

                Bukkit.getScheduler().runTask(plugin, () -> {
                    player.kickPlayer(ChatColor.RED + "[ChatFilter]\n광고성 채팅 유포는 허용되지 않습니다.");
                    Bukkit.broadcastMessage(ChatColor.RED + player.getName() + "님이 광고성 채팅을 작성하여 채팅 삭제 및 임시 차단을 당하였습니다!");
                });
                return;
            }
        }

        // 2. 욕설 체크
        String detectedSwear = null;
        for (String swear : swearWords) {
            if (normalizedMessage.contains(swear)) {
                detectedSwear = swear;
                break;
            }
        }

        if (detectedSwear != null) {
            // 플러그인 폴더 내 logs.txt 에 저장
            logToFile("욕설/필터", String.format("유저: %s | 감지단어: %s | 원본: %s | 전처리: %s",
                    player.getName(), detectedSwear, originalMessage, normalizedMessage));

            // 기존 콘솔창 백업 로그
            plugin.getLogger().info(String.format("[욕설 필터링] 유저: %s | 감지단어: %s | 원본: %s", player.getName(), detectedSwear, originalMessage));

            // 채팅 문장을 ***로 치환
            event.setMessage("***");

            // 당사자 경고
            player.sendMessage(ChatColor.RED + "[경고] 서버 내에서 욕설 사용은 금지되어 있습니다.");
        }
    }

    /**
     * plugins/ChatFilter/logs.txt 파일에 실시간으로 로그를 기록하는 메서드
     */
    private void logToFile(String type, String message) {
        try {
            File dataFolder = plugin.getDataFolder();
            // 폴더가 없으면 생성 (방어 코드)
            if (!dataFolder.exists()) {
                dataFolder.mkdirs();
            }

            File logFile = new File(dataFolder, "logs.txt");

            // 현재 시간 포맷 설정 (Java 21)
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String logLine = String.format("[%s] [%s] %s%n", timestamp, type, message);

            // 파일이 없으면 만들고, 있으면 이어서 쓰기(APPEND)
            Files.writeString(logFile.toPath(), logLine,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (IOException e) {
            plugin.getLogger().severe("logs.txt 파일에 로그를 적는 중 에러가 발생했습니다: " + e.getMessage());
        }
    }
}
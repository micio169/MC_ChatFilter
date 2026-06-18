package com.taekbly.chatfilter;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;

public final class ChatFilter extends JavaPlugin implements CommandExecutor {

    private ChatListener chatListener;

    @Override
    public void onEnable() {
        // 1. 기본 콘피그 설정 (기본 욕설 및 광고 도메인 대량 추가)
        getConfig().options().copyDefaults(true);

        List<String> defaultSwears = Arrays.asList(
                "시발", "씨발", "개새끼", "병신", "존나", "좆", "씹", "새끼", "지랄", "염병",
                "미친놈", "미친년", "닥쳐", "아가리", "호로", "느금", "니엄", "찐따", "호구",
                "한남", "한녀", "벌레", "일베", "노무", "틀딱", "맘충"
        );
        List<String> defaultAds = Arrays.asList(
                ".com", ".net", ".kr", ".org", ".xyz", "discord.gg", "open.kakao",
                "스토어", "트위치", "아프리카", "유튜브 채널"
        );

        getConfig().addDefault("swear-words", defaultSwears);
        getConfig().addDefault("ad-domains", defaultAds);
        saveDefaultConfig();

        // 2. 리스너 및 명령어 등록
        this.chatListener = new ChatListener(this);
        getServer().getPluginManager().registerEvents(chatListener, this);
        this.getCommand("욕설추가").setExecutor(this);

        getLogger().info("ChatFilter 플러그인이 성공적으로 활성화되었습니다.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("욕설추가")) {
            // OP 권한 체크
            if (!sender.isOp()) {
                sender.sendMessage(ChatColor.RED + "이 명령어를 사용할 권한(OP)이 없습니다.");
                return true;
            }

            if (args.length == 0) {
                sender.sendMessage(ChatColor.RED + "사용법: /욕설추가 [단어]");
                return true;
            }

            String wordToAdd = args[0];
            List<String> currentWords = getConfig().getStringList("swear-words");

            if (currentWords.contains(wordToAdd)) {
                sender.sendMessage(ChatColor.YELLOW + "'" + wordToAdd + "'은(는) 이미 등록된 욕설입니다.");
                return true;
            }

            // 리스트에 추가 후 파일 저장
            currentWords.add(wordToAdd);
            getConfig().set("swear-words", currentWords);
            saveConfig();

            // 실시간으로 리스너의 필터 목록 새로고침
            chatListener.reloadLists();

            sender.sendMessage(ChatColor.GREEN + "[ChatFilter] '" + wordToAdd + "' 단어가 욕설 목록에 추가되었습니다.");
            return true;
        }
        return false;
    }
}
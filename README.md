# 🛡️ ChatFilter

<p align="center">
  <img src="https://img.shields.io/badge/Minecraft-1.21.1+-2A6EBB?style=for-the-badge&logo=minecraft&logoColor=white">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/License-Exclusive-red?style=for-the-badge">
</p>

<p align="center">
  <b>마인크래프트 Paper/Spigot 서버를 위한 고성능 실시간 채팅 필터링 및 광고 차단 솔루션</b><br>
  정교한 텍스트 정규화 알고리즘을 통해 공백, 숫자, 특수문자를 악용한 교묘한 우회 시도를 완벽하게 분쇄합니다.
</p>

---

## 📢 개발자 및 식별자 안내 (Author & Namespace Notice)

> 💡 **중요 안내 사항**
> 본 플러그인의 소스코드 내 `groupId`(`com.taekbly`) 및 패키지 경로에 포함된 **`taekbly`**는 개발자의 **과거 닉네임 파편**입니다. 
>
> 프로젝트 생성 당시 이전 프로젝트의 템플릿과 세팅이 습관적으로 반영되어 레거시 식별자가 그대로 사용되었으나, 본 소프트웨어의 실제 소유권자 및 유일한 개발자는 **`micio`** 임을 명확히 밝힙니다. 
> 모든 저작권 및 라이센스 권한은 **micio**에게 귀속됩니다.

---

## ✨ Key Features

* **⚡ 강력한 정규화 기반 우회 방지 (Regex Bypass Protection)**
  * 채팅 내의 모든 공백, 숫자, 특수문자를 제거하고 소문자로 변환하여 필터링 리스트와 대조합니다.
  * *Example:* `시1발`, `시   발`, `시!!발` ➔ 전부 감지되어 깔끔하게 차단
* **🧼 Minimalist 클린 채팅 전환**
  * 욕설 적발 시 채팅창의 흐름을 방해하는 경고 도배 대신, 대상 문장만 담백하게 `***`로 치환합니다.
* **🚫 광고성 유포자 즉시 사법 조치**
  * 도메인, 디스코드 초댓링크 등의 광고성 패턴 감지 시 해당 유저를 서버에서 즉시 **Kick** 처리합니다.
  * 킥과 동시에 전체 유저에게 눈에 띄는 빨간색 브로드캐스트 경고 공지사항을 송출합니다.
* **Dynamic 인게임 명령어 인덱싱**
  * OP 권한을 가진 관리자는 서버를 재시작하거나 콘피그를 리로드할 필요 없이 인게임 명령어로 필터를 실시간 추가할 수 있습니다.
* **📂 독립형 독자 로그 시스템 (`logs.txt`)**
  * 다른 플러그인 메시지와 섞여 분실되기 쉬운 콘솔 로그 대신, 플러그인 자체 폴더 내에 [시간/타입/원본/전처리문장]을 가독성 높게 저장합니다.

---

## 🛠️ Commands & Permissions

| Command | Description | Permission |
| :--- | :--- | :--- |
| `/욕설추가 [단어]` | 입력한 단어를 필터링 목록에 실시간 추가 및 영구 저장합니다. | `OP` |

---

## ⚙️ Environment

* **Language:** Java 21 (OpenJDK 21)
* **Build Tool:** Maven
* **Target API:** Spigot / Paper API 1.21.1+ (Lower versions not tested)

---

## 📝 License & Copyright

Copyright © 2026 **micio**. All rights reserved.

* **Commercial Use:** 본 소프트웨어는 개인, 공공, 상업적 마인크래프트 서버 환경에서 자유롭게 도입하여 사용할 수 있습니다.
* **Distribution:** 어떠한 형태든 본 소스코드 및 컴파일된 바이너리(.jar)의 **무단 전재, 복제, 수정 및 재배포를 절대 금지**합니다.
* **Reference:** 본 소스코드의 구조나 우회 방지 로직 등을 참고 혹은 인용하여 새로운 개발을 진행할 경우, 반드시 저작권자명(**micio**) 또는 **본 GitHub 저장소 링크**를 식별 가능한 형태로 명시해야 합니다.

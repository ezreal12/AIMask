# AIMask

Last updated: 2026-12-20

Android 실험용 앱으로, 화면 위에 떠 있는 플로팅 버튼과 접근성 서비스를 이용해 현재 포커스된 입력 필드에 텍스트를 자동 입력하는 기능을 구현한 프로젝트다. 메인 화면 제목("스크린샷 OCR 및 AI 자동입력")과 일부 상수에는 OCR·AI 연동을 염두에 둔 값이 있지만, 현재 코드에서 실제 스크린샷 캡처·OCR·AI API 호출은 구현되어 있지 않다.

## 주요 기능 / 용도

- **플로팅 버튼 (`FloatingButtonService`, `ButtonLayoutManager`)**: `SYSTEM_ALERT_WINDOW` 오버레이 권한으로 화면 위에 버튼을 표시하고, 드래그로 위치를 옮기며, 버튼을 누르면 등록된 리스너에게 클릭 이벤트를 전달한다. 포그라운드 서비스로 실행된다.
- **자동 입력 (`AutoInputService`, `InputFieldDetector`)**: `AccessibilityService`로 포커스된 입력 필드를 감지하고, `ACTION_SET_TEXT` 로 텍스트를 삽입(`inputText`)하거나 기존 텍스트 뒤에 추가(`appendText`)한다.
- **플로팅 버튼 → 자동 입력 연결**: 플로팅 버튼 클릭 시 `AutoInputService` 가 실행 중이면 테스트 문자열을 현재 입력 필드에 자동 입력한다. 서비스가 없으면 스크린샷 요청 리스너 또는 브로드캐스트를 호출한다.
- **테스트 화면 (디버그 모드)**: `TestAutoInputActivity`(접근성 서비스 상태 확인·활성화, 자동 입력 테스트)와 `TestFloatingButtonActivity`(오버레이 권한 요청, 서비스 시작/중지, 버튼 표시/숨김, 자동 입력 서비스 활성화)를 제공한다. 두 버튼은 `Constants.DEBUG_MODE` 가 `true` 일 때 메인 화면에 표시된다.

## 사용법 / 실행 방법

요구 도구: Android SDK(compileSdk 35), Gradle Wrapper(`gradlew` / `gradlew.bat`, Gradle 8.11.1). 프로젝트의 Java 소스/타깃 호환성은 11이다 (`app/build.gradle`).

```bash
# 디버그 APK 빌드 (Windows)
gradlew.bat assembleDebug

# macOS/Linux
./gradlew assembleDebug
```

기기/에뮬레이터에 APK를 설치한 뒤:

1. 앱 실행 → 메인 화면의 `자동 입력 테스트` 또는 `플로팅 버튼 테스트` 진입 (`DEBUG_MODE = true` 기본값).
2. `자동 입력 서비스 활성화`(또는 `접근성 설정 열기`)로 시스템 접근성 설정에서 "자동 입력 서비스"를 켠다.
3. 플로팅 버튼 테스트 화면에서 `화면 오버레이 권한`을 허용하고 `서비스 시작`을 누른다.
4. 다른 앱의 입력 필드에 포커스를 둔 상태에서 플로팅 버튼을 누르면 접근성 서비스가 감지한 입력 필드에 테스트 텍스트를 입력한다.

## 저장소 구조

```
AIMask/
├── build.gradle, settings.gradle, gradle.properties
├── gradle/libs.versions.toml            # AGP 8.9.0, AndroidX 의존성 버전
├── gradlew, gradlew.bat, gradle/wrapper/
└── app/
    ├── build.gradle                     # namespace/applicationId com.siusiu.screenshot, minSdk 29, targetSdk 35
    └── src/main/
        ├── AndroidManifest.xml          # 서비스·액티비티·권한 선언
        ├── java/com/siusiu/screenshot/
        │   ├── MainActivity.java
        │   ├── modules/floating/        # FloatingButtonService, ButtonLayoutManager
        │   ├── modules/input/           # AutoInputService, InputFieldDetector
        │   ├── test/                    # TestAutoInputActivity, TestFloatingButtonActivity
        │   └── utils/                   # Constants, ImageUtil, LogUtil, StorageUtil
        └── res/                         # layout, drawable, xml(accessibility_service_config 등), values
```

## 요구사항 / 주의사항

- `minSdk 29`, `targetSdk 35`, Java 11 소스/타깃 호환성 (`app/build.gradle`).
- 매니페스트에 `BIND_ACCESSIBILITY_SERVICE`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_DATA_SYNC`, `POST_NOTIFICATIONS`, `SYSTEM_ALERT_WINDOW` 권한이 선언되어 있다.
- `Constants.java` 에 `API_BASE_URL`(`https://api.openai.com/v1`), `DEFAULT_MODEL`(`gpt-3.5-turbo`), OCR 관련 상수와 설정 키가 정의되어 있으나, 이를 사용하는 네트워크/OCR 구현은 현재 저장소에 없다.
- 스크린샷 캡처 로직은 아직 없으며, `TestFloatingButtonActivity.onScreenshotRequested()` 는 안내 토스트만 표시한다.
- 테스트용 문자열 자동 입력은 접근성 서비스가 활성화되어 있고 감지 가능한 입력 필드가 있을 때만 동작한다.

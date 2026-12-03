# spring-cloud-config-client

Config Server에서 설정을 받아 쓰는 Client입니다.

환경: Spring Boot 3.2 · Spring Cloud 2023.0 · JDK 17

## 설정

`application.yml`에서 Config Server 주소와 읽어 올 설정을 지정합니다.

| 항목 | 값 |
|---|---|
| 포트 | 9092 |
| Config Server | http://localhost:9091 |
| 애플리케이션 이름 | config |
| 프로파일 | local |

## 클래스

| 클래스 | 내용 |
|---|---|
| ConfigController | `/config`로 Config Server에서 받은 설정 값 조회 |
| ConfigService, ConfigStaticService | `@Value`로 설정 값 주입 |
| ConfigDynamicService | `@RefreshScope`를 붙여 재시작 없이 설정 값을 다시 읽는 예 |

## 실행

Config Server를 먼저 실행한 뒤 실행합니다.

```bash
./gradlew bootRun
```

```bash
curl http://localhost:9092/config
```

## 참고

- [Spring Cloud Config](https://docs.spring.io/spring-cloud-config/docs/current/reference/html/)

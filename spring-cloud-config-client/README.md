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
| ConfigController | `/static/config`, `/dynamic/config`로 설정 값 조회 |
| ConfigStaticService | `@Value`로 설정 값 주입. 시작 시점의 값을 유지 |
| ConfigDynamicService | `@RefreshScope`를 붙여 재시작 없이 설정 값을 다시 읽음 |

## 실행

Config Server를 먼저 실행한 뒤 실행합니다.

```bash
./gradlew bootRun
```

`Config.http` 파일로 요청을 보내거나 아래 명령으로 확인합니다.

```bash
curl http://localhost:9092/static/config
```

```bash
curl http://localhost:9092/dynamic/config
```

## 설정 갱신

설정 저장소의 값을 바꾼 뒤 아래 주소를 호출하면 Client가 Config Server에서 설정을 다시 읽습니다.

```bash
curl -X POST http://localhost:9092/actuator/refresh
```

갱신 후 `/dynamic/config`는 바뀐 값을, `/static/config`는 시작 시점의 값을 돌려줍니다.

## 참고

- [Spring Cloud Config](https://docs.spring.io/spring-cloud-config/docs/current/reference/html/)

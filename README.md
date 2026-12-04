# spring-cloud-config

Spring Cloud Config로 설정을 외부 저장소에서 관리하는 예제입니다.
폴더마다 독립된 Gradle 프로젝트입니다.

| 폴더 | 내용 |
|---|---|
| [spring-cloud-config-server](spring-cloud-config-server) | Git 저장소의 설정 파일을 읽어 제공하는 Config Server |
| [spring-cloud-config-client](spring-cloud-config-client) | Config Server에서 설정을 받아 쓰는 Client. @RefreshScope로 재시작 없이 설정 갱신 |

환경: Spring Boot 3.2 · JDK 17

설정 파일은 [spring-cloud-config-properties](https://github.com/tychejin1218/spring-cloud-config-properties) 저장소에 있습니다.

## 실행

server(9091 포트)를 먼저 실행한 뒤 client(9092 포트)를 실행합니다.

```bash
./gradlew bootRun
```

client에서 Config Server로부터 받은 설정 값을 확인합니다. `/static/config`는 시작 시점의 값을, `/dynamic/config`는 갱신된 값을 돌려줍니다.

```bash
curl http://localhost:9092/static/config
```

```bash
curl http://localhost:9092/dynamic/config
```

설정 저장소의 값을 바꾼 뒤에는 아래 주소를 호출해 재시작 없이 다시 읽습니다.

```bash
curl -X POST http://localhost:9092/actuator/refresh
```

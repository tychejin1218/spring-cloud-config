# spring-cloud-config-server

Git 저장소의 설정 파일을 읽어 Client에 제공하는 Config Server입니다.

환경: Spring Boot 3.2 · Spring Cloud 2023.0 · JDK 17

## 설정

`application.yml`에서 설정 파일이 있는 Git 저장소와 브랜치를 지정합니다.

| 항목 | 값 |
|---|---|
| 포트 | 9091 |
| 설정 저장소 | [spring-cloud-config-properties](https://github.com/tychejin1218/spring-cloud-config-properties) |
| 브랜치 | main |

## 실행

```bash
./gradlew bootRun
```

`/{application}/{profile}` 주소로 설정이 읽히는지 확인합니다.

```bash
curl http://localhost:9091/config/local
```

## 참고

- [Spring Cloud Config](https://docs.spring.io/spring-cloud-config/docs/current/reference/html/)

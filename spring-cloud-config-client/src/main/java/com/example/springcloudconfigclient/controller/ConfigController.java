package com.example.springcloudconfigclient.controller;

import com.example.springcloudconfigclient.service.ConfigDynamicService;
import com.example.springcloudconfigclient.service.ConfigStaticService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

  private final ConfigStaticService configStaticService;
  private final ConfigDynamicService configDynamicService;

  public ConfigController(
      ConfigStaticService configStaticService,
      ConfigDynamicService configDynamicService) {
    this.configStaticService = configStaticService;
    this.configDynamicService = configDynamicService;
  }

  /**
   * 애플리케이션 시작 시점에 읽은 설정 값을 조회
   *
   * @return 시작 시점의 설정 값
   */
  @GetMapping("/static/config")
  public ResponseEntity<Map<String, String>> getStaticConfig() {
    return ResponseEntity.ok(configStaticService.getConfig());
  }

  /**
   * /actuator/refresh 호출 후 다시 읽은 설정 값을 조회
   *
   * @return 갱신된 설정 값
   */
  @GetMapping("/dynamic/config")
  public ResponseEntity<Map<String, String>> getDynamicConfig() {
    return ResponseEntity.ok(configDynamicService.getConfig());
  }
}

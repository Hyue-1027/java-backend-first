package com.xkcoding.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

  @GetMapping("/users")
  public List<String> getUsers(@RequestParam(required = false, defaultValue = "all") String type) {
    if ("admin".equalsIgnoreCase(type)) {
      return Arrays.asList("管理员A", "管理员B");
    } else if ("vip".equalsIgnoreCase(type)) {
      return Arrays.asList("VIP用户1", "VIP用户2");
    } else {
      // 默认返回所有用户
      return Arrays.asList("张三", "李四", "王五");
    }
  }
}

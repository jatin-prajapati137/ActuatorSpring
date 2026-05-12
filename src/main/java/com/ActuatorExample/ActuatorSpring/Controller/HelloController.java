package com.ActuatorExample.ActuatorSpring.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloController {

//    Monitoring and managing applications in production is essential to ensure stability and
//    performance. Spring Boot Actuator provides built-in features to track application health,
//    metrics, and internal state through easy-to-use endpoints.

//    Exposes production-ready endpoints (like /actuator/health) to check application status
//    Supports monitoring via HTTP endpoints and JMX integration
//    Helps track metrics, performance, and system behavior for better management

    @GetMapping
    public String Hello(){
        return "HELLO MY NAME IS ACTUATOR IN SPRING BOOT APPLICATION";
    }
}

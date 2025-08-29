package ru.netology.Config_Client;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.cloud.config.import=optional:configserver:"
})
class ConfigClientApplicationTests {

    @Test
    void contextLoads() {

    }
}
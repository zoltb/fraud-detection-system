package hu.zoltanb.projects.fraud.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "fraud")
@Data
public class FraudAppConfig {

    private Detection detection = new Detection();
    private Generator generator = new Generator();

    @Data
    public static class Detection {
        private List<String> detectors = new ArrayList<>();
        private CardTest cardTest = new CardTest();
        private Velocity velocity = new Velocity();

        @Data
        public static class CardTest {
            private BigDecimal amountLimit;
            private int countLimit;
            private int durationMinutes;
        }

        @Data
        public static class Velocity {
            private int countLimit;
            private int durationMinutes;
        }
    }

    @Data
    public static class Generator {
        // Getters and Setters or @Data annotation from Lombok)
        private String baseUrl;
        private int transactionCount;
        private long initialDelay; // eg.: in YAML-ben: initial-delay

        private long minUserId;
        private long maxUserId;
        private long minMerchantId;
        private long maxMerchantId;
        private double minAmount;
        private double maxAmount;
        private int sleepMs;
    }
}
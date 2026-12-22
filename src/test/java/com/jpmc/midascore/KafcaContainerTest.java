package com.jpmc.midascore;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.utility.DockerImageName;
public class KafcaContainerTest {

    @Test
    void testKafkaStartup() {
        try (KafkaContainer kafka = new KafkaContainer(
                DockerImageName.parse("confluentinc/cp-kafka:7.2.1"))) {
            kafka.start();
            System.out.println("Kafka started at: " + kafka.getBootstrapServers());
        }
    }
}

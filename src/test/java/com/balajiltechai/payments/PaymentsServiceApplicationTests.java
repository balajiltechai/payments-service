package com.balajiltechai.payments;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PaymentsServiceApplicationTests {

    @Autowired
    private PaymentRepository repository;

    @Test
    void contextLoads() {
        assertThat(repository).isNotNull();
    }

    @Test
    void savesAndReadsPayment() {
        Payment saved = repository.save(new Payment("REF-001", new BigDecimal("42.50"), "USD"));
        assertThat(saved.getId()).isNotNull();
        assertThat(repository.findById(saved.getId())).isPresent();
    }
}

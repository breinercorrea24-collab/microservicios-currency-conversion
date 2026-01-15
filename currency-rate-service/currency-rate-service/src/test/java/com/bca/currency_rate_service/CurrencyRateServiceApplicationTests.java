package com.bca.currency_rate_service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
@DisplayName("CurrencyRateServiceApplication Tests")
class CurrencyRateServiceApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	@BeforeEach
	void setUp() {
		assertNotNull(applicationContext, "ApplicationContext must be loaded");
	}

	@Test
    void mainMethodIsCovered() {
        CurrencyRateServiceApplication.main(new String[] {});
    }
}

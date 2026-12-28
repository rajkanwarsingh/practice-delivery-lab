package com.example.java_demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class JavaDemoApplicationTests {

	@Test
	void contextLoads() {
	}

	// Intially Failed - Fails on purpose: 2 + 2 is 4, not 5.
	// Updated the Code to give a pass
	@Test
	void twoPlusTwoEqualsfour() {
		assertEquals(4, 2 + 2);
	}

}

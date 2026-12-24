package com.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

  private final App app = new App();

  @Test
  void addShouldReturnSumOfTwoNumbers() {
    assertEquals(5, app.add(2, 3));
  }

  @Test
  void greetShouldReturnFormattedMessage() {
    assertEquals("Hello, Jenkins!", app.greet("Jenkins"));
  }

  // TODO (Challenge 2): Uncomment this test, commit, and push to see the
  // pipeline fail at the Test stage and skip Scan and Deploy!
  //
  // @Test
  // void failingTestToBreakThePipeline() {
  //   assertEquals(99, app.subtract(10, 4));
  // }
}

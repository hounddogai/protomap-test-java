package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DriverExceptionNameLengthRule rule = new DriverExceptionNameLengthRule(32);
        DriverException item = DriverExceptions.newDriverException("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

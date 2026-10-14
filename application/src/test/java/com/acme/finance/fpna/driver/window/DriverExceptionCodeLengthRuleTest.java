package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DriverExceptionCodeLengthRule rule = new DriverExceptionCodeLengthRule(120);
        DriverException item = DriverExceptions.newDriverException("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

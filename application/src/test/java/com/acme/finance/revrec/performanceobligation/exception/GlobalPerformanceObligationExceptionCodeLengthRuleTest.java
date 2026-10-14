package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalPerformanceObligationExceptionCodeLengthRule rule = new GlobalPerformanceObligationExceptionCodeLengthRule(32);
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

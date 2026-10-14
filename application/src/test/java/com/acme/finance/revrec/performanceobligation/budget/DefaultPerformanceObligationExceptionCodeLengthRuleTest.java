package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultPerformanceObligationExceptionCodeLengthRule rule = new DefaultPerformanceObligationExceptionCodeLengthRule(64);
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackPerformanceObligationExceptionCodeLengthRule rule = new FallbackPerformanceObligationExceptionCodeLengthRule(80);
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

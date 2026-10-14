package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPerformanceObligationExceptionRequiredCodeRule rule = new FallbackPerformanceObligationExceptionRequiredCodeRule(
                "fallback performance obligation exception needs an entry");
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

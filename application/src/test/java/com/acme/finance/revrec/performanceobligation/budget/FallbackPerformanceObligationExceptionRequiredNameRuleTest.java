package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackPerformanceObligationExceptionRequiredNameRule rule = new FallbackPerformanceObligationExceptionRequiredNameRule(
                "fallback performance obligation exception needs an entry");
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

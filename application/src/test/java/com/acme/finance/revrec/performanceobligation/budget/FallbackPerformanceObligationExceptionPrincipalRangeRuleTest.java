package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        FallbackPerformanceObligationExceptionPrincipalRangeRule rule = new FallbackPerformanceObligationExceptionPrincipalRangeRule(2.9, 318.6);
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("x", "y");
        item.setPrincipal(320.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

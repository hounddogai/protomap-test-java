package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationWindowExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PerformanceObligationWindowExpiresAtRangeRule rule = new PerformanceObligationWindowExpiresAtRangeRule(32, 86400);
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

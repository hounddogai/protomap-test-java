package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RollingPerformanceObligationThresholdDiscountRangeRule rule = new RollingPerformanceObligationThresholdDiscountRangeRule(0.0, 2780.9);
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("x", "y");
        item.setDiscount(2782.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

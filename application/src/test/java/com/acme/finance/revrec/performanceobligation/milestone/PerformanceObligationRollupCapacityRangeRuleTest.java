package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PerformanceObligationRollupCapacityRangeRule rule = new PerformanceObligationRollupCapacityRangeRule(32, 255);
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

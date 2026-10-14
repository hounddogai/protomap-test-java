package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationCycleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FallbackPerformanceObligationCycleCapacityRangeRule rule = new FallbackPerformanceObligationCycleCapacityRangeRule(64, 80);
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

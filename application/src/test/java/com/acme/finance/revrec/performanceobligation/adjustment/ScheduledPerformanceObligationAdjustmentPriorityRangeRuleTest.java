package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ScheduledPerformanceObligationAdjustmentPriorityRangeRule rule = new ScheduledPerformanceObligationAdjustmentPriorityRangeRule(255, 1000);
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

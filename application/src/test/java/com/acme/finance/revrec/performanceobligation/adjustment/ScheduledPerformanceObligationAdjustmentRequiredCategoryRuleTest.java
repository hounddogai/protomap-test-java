package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScheduledPerformanceObligationAdjustmentRequiredCategoryRule rule = new ScheduledPerformanceObligationAdjustmentRequiredCategoryRule(
                "scheduled performance obligation adjustment needs a value");
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

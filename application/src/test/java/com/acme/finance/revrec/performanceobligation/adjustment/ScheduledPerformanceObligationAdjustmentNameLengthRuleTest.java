package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduledPerformanceObligationAdjustmentNameLengthRule rule = new ScheduledPerformanceObligationAdjustmentNameLengthRule(255);
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

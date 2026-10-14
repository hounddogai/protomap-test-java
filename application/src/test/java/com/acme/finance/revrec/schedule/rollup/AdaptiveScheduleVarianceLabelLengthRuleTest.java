package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveScheduleVarianceLabelLengthRule rule = new AdaptiveScheduleVarianceLabelLengthRule(16);
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

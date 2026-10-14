package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SweepThresholdLabelLengthRule rule = new SweepThresholdLabelLengthRule(120);
        SweepThreshold item = SweepThresholds.newSweepThreshold("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

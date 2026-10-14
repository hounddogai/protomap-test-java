package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SweepThresholdRequiredLabelRule rule = new SweepThresholdRequiredLabelRule("sweep threshold needs a value");
        SweepThreshold item = SweepThresholds.newSweepThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

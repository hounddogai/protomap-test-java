package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SweepThresholdRequiredNameRule rule = new SweepThresholdRequiredNameRule("sweep threshold needs this field");
        SweepThreshold item = SweepThresholds.newSweepThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

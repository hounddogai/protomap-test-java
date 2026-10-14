package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SweepTierRequiredLabelRule rule = new SweepTierRequiredLabelRule("sweep tier needs a value");
        SweepTier item = SweepTiers.newSweepTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

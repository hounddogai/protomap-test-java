package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimarySweepTierRequiredLabelRule rule = new PrimarySweepTierRequiredLabelRule("primary sweep tier needs an entry");
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

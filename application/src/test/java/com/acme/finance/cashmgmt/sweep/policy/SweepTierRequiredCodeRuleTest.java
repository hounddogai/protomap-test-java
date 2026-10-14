package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepTierRequiredCodeRule rule = new SweepTierRequiredCodeRule("sweep tier needs an entry");
        SweepTier item = SweepTiers.newSweepTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

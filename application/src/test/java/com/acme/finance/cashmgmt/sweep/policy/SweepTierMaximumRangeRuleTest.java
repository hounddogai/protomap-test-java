package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepTierMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SweepTierMaximumRangeRule rule = new SweepTierMaximumRangeRule(4.7, 2017.8);
        SweepTier item = SweepTiers.newSweepTier("x", "y");
        item.setMaximum(2019.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

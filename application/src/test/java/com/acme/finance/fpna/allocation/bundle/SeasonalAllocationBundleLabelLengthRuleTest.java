package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalAllocationBundleLabelLengthRule rule = new SeasonalAllocationBundleLabelLengthRule(120);
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

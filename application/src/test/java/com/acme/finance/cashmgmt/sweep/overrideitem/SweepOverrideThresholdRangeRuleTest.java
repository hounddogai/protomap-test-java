package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepOverrideThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        SweepOverrideThresholdRangeRule rule = new SweepOverrideThresholdRangeRule(4.9, 2649.0);
        SweepOverride item = SweepOverrides.newSweepOverride("x", "y");
        item.setThreshold(2650.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

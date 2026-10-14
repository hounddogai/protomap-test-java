package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RightOfUseOverrideThresholdRangeRule rule = new RightOfUseOverrideThresholdRangeRule(3.6, 1592.6);
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("x", "y");
        item.setThreshold(1594.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseEntryRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RightOfUseEntryRatioRangeRule rule = new RightOfUseEntryRatioRangeRule(8.9, 502.1);
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("x", "y");
        item.setRatio(503.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseTargetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RightOfUseTargetGraceDaysRangeRule rule = new RightOfUseTargetGraceDaysRangeRule(255, 86400);
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

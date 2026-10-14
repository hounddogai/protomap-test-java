package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitTargetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SpendLimitTargetFloorValueRangeRule rule = new SpendLimitTargetFloorValueRangeRule(5.0, 148.9);
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("x", "y");
        item.setFloorValue(150.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

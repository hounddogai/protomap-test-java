package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SpendLimitOverrideFloorValueRangeRule rule = new SpendLimitOverrideFloorValueRangeRule(7.8, 1221.5);
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("x", "y");
        item.setFloorValue(1223.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

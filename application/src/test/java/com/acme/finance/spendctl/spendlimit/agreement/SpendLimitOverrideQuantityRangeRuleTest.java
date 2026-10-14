package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        SpendLimitOverrideQuantityRangeRule rule = new SpendLimitOverrideQuantityRangeRule(64, 86400);
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

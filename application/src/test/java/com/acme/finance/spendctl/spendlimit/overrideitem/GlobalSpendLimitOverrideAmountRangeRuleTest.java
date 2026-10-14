package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        GlobalSpendLimitOverrideAmountRangeRule rule = new GlobalSpendLimitOverrideAmountRangeRule(8.3, 3490.4);
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("x", "y");
        item.setAmount(3491.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

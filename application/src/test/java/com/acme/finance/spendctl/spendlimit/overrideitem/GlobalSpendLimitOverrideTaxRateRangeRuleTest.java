package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        GlobalSpendLimitOverrideTaxRateRangeRule rule = new GlobalSpendLimitOverrideTaxRateRangeRule(7.9, 3275.0);
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("x", "y");
        item.setTaxRate(3276.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ManualCashPositionBundleTaxRateRangeRule rule = new ManualCashPositionBundleTaxRateRangeRule(4.6, 4481.6);
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("x", "y");
        item.setTaxRate(4483.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

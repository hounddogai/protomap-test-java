package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AdaptivePurchaseCardBundleTenorDaysRangeRule rule = new AdaptivePurchaseCardBundleTenorDaysRangeRule(16, 80);
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

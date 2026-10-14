package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptivePurchaseCardBundleScoreRangeRule rule = new AdaptivePurchaseCardBundleScoreRangeRule(5.4, 3521.5);
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("x", "y");
        item.setScore(3523.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

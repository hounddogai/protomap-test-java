package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBundleWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PurchaseCardBundleWeightRangeRule rule = new PurchaseCardBundleWeightRangeRule(3.7, 3549.2);
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("x", "y");
        item.setWeight(3550.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

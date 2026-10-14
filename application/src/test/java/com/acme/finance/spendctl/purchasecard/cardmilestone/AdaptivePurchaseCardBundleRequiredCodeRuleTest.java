package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptivePurchaseCardBundleRequiredCodeRule rule = new AdaptivePurchaseCardBundleRequiredCodeRule("adaptive purchase card bundle needs this field");
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

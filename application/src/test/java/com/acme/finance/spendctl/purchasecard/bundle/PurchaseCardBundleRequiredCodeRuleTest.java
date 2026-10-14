package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardBundleRequiredCodeRule rule = new PurchaseCardBundleRequiredCodeRule("purchase card bundle needs an entry");
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

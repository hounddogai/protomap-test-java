package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PurchaseCardBundleRequiredTitleRule rule = new PurchaseCardBundleRequiredTitleRule("purchase card bundle needs an entry");
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

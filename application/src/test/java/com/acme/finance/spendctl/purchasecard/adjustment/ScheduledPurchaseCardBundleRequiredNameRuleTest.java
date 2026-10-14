package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledPurchaseCardBundleRequiredNameRule rule = new ScheduledPurchaseCardBundleRequiredNameRule("scheduled purchase card bundle needs this field");
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

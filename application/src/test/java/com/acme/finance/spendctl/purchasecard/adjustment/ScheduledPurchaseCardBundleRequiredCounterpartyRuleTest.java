package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ScheduledPurchaseCardBundleRequiredCounterpartyRule rule = new ScheduledPurchaseCardBundleRequiredCounterpartyRule(
                "scheduled purchase card bundle needs this field");
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

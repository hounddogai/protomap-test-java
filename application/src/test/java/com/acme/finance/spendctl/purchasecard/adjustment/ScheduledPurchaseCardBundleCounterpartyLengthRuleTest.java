package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ScheduledPurchaseCardBundleCounterpartyLengthRule rule = new ScheduledPurchaseCardBundleCounterpartyLengthRule(32);
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("x", "y");
        item.setCounterparty("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

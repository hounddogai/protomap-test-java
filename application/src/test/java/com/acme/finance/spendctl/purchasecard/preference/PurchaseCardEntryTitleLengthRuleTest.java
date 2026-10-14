package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PurchaseCardEntryTitleLengthRule rule = new PurchaseCardEntryTitleLengthRule(3600);
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

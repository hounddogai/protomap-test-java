package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardEntryRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PurchaseCardEntryRegionLengthRule rule = new PurchaseCardEntryRegionLengthRule(32);
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

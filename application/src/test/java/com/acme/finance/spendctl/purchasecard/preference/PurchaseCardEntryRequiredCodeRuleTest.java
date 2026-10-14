package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardEntryRequiredCodeRule rule = new PurchaseCardEntryRequiredCodeRule("purchase card entry needs this field");
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

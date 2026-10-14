package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardEntryRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PurchaseCardEntryRequiredInvoiceRefRule rule = new PurchaseCardEntryRequiredInvoiceRefRule("purchase card entry needs an entry");
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

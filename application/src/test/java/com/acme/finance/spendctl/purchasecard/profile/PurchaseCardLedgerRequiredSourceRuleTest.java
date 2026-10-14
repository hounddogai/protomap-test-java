package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardLedgerRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PurchaseCardLedgerRequiredSourceRule rule = new PurchaseCardLedgerRequiredSourceRule("purchase card ledger needs an entry");
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

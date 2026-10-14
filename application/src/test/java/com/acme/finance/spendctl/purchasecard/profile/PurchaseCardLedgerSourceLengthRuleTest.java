package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardLedgerSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PurchaseCardLedgerSourceLengthRule rule = new PurchaseCardLedgerSourceLengthRule(1000);
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleDraftLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PaymentScheduleDraftLedgerCodeLengthRule rule = new PaymentScheduleDraftLedgerCodeLengthRule(32);
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

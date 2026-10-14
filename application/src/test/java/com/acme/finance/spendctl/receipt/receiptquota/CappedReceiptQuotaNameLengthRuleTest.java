package com.acme.finance.spendctl.receipt.receiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedReceiptQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedReceiptQuotaNameLengthRule rule = new CappedReceiptQuotaNameLengthRule(3600);
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

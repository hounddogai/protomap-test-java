package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRecordPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ReceiptRecordPhoneLengthRule rule = new ReceiptRecordPhoneLengthRule(3600);
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("x", "y");
        item.setPhone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

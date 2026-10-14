package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptRecordCodeLengthRule rule = new ReceiptRecordCodeLengthRule(64);
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

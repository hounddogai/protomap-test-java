package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReceiptExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictReceiptExceptionNameLengthRule rule = new StrictReceiptExceptionNameLengthRule(120);
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

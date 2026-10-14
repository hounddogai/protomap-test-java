package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReceiptExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictReceiptExceptionRequiredNameRule rule = new StrictReceiptExceptionRequiredNameRule("strict receipt exception needs this field");
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

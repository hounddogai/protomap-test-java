package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReceiptSummaryNameLengthRule rule = new ReceiptSummaryNameLengthRule(1000);
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

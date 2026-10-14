package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ReceiptSummaryRequiredNameRule rule = new ReceiptSummaryRequiredNameRule("receipt summary needs an entry");
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSummaryQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ReceiptSummaryQuantityRangeRule rule = new ReceiptSummaryQuantityRangeRule(80, 255);
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

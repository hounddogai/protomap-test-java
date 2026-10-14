package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBaselineRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ReceiptBaselineRetriesRangeRule rule = new ReceiptBaselineRetriesRangeRule(80, 86400);
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

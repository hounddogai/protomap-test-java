package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBaselineValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ReceiptBaselineValueDateRangeRule rule = new ReceiptBaselineValueDateRangeRule(16, 1000);
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

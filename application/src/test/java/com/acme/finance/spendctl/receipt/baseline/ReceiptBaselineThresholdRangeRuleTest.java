package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBaselineThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ReceiptBaselineThresholdRangeRule rule = new ReceiptBaselineThresholdRangeRule(5.1, 1199.6);
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("x", "y");
        item.setThreshold(1201.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

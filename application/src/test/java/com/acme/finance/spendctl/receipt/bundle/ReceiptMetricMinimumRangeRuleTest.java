package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptMetricMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ReceiptMetricMinimumRangeRule rule = new ReceiptMetricMinimumRangeRule(1.6, 2817.6);
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("x", "y");
        item.setMinimum(2819.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

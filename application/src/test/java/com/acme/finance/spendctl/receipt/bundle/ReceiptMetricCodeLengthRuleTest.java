package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptMetricCodeLengthRule rule = new ReceiptMetricCodeLengthRule(16);
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

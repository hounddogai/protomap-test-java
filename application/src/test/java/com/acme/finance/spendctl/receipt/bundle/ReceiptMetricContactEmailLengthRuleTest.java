package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMetricContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ReceiptMetricContactEmailLengthRule rule = new ReceiptMetricContactEmailLengthRule(86400);
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReconciliationMetricLabelLengthRule rule = new ReconciliationMetricLabelLengthRule(16);
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

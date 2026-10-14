package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationMetricCodeLengthRule rule = new ReconciliationMetricCodeLengthRule(255);
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

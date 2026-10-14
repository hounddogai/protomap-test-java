package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationMetricPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ReconciliationMetricPrincipalRangeRule rule = new ReconciliationMetricPrincipalRangeRule(6.9, 325.3);
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("x", "y");
        item.setPrincipal(326.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

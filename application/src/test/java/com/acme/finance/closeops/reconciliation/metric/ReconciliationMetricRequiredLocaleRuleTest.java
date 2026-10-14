package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMetricRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ReconciliationMetricRequiredLocaleRule rule = new ReconciliationMetricRequiredLocaleRule("reconciliation metric needs a value");
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PendingProvisionMetricEndsAtRangeRule rule = new PendingProvisionMetricEndsAtRangeRule(120, 86400);
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

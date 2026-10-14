package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingProvisionMetricCodeLengthRule rule = new PendingProvisionMetricCodeLengthRule(255);
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

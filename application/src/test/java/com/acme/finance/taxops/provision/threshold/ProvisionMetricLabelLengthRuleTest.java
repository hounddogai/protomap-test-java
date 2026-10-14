package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ProvisionMetricLabelLengthRule rule = new ProvisionMetricLabelLengthRule(86400);
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

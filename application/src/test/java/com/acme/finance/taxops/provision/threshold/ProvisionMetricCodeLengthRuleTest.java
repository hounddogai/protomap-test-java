package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionMetricCodeLengthRule rule = new ProvisionMetricCodeLengthRule(3600);
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

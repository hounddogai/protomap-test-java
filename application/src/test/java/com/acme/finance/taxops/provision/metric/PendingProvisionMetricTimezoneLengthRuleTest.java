package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PendingProvisionMetricTimezoneLengthRule rule = new PendingProvisionMetricTimezoneLengthRule(32);
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("x", "y");
        item.setTimezone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

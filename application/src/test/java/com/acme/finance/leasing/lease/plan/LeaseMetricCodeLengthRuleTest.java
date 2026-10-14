package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseMetricCodeLengthRule rule = new LeaseMetricCodeLengthRule(64);
        LeaseMetric item = LeaseMetrics.newLeaseMetric("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

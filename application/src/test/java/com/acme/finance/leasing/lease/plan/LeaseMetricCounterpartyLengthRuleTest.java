package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseMetricCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        LeaseMetricCounterpartyLengthRule rule = new LeaseMetricCounterpartyLengthRule(80);
        LeaseMetric item = LeaseMetrics.newLeaseMetric("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

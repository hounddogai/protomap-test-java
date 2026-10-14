package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseMetricRequiredCodeRule rule = new LeaseMetricRequiredCodeRule("lease metric needs this field");
        LeaseMetric item = LeaseMetrics.newLeaseMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMetricAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LeaseMetricAmountRangeRule rule = new LeaseMetricAmountRangeRule(0.1, 1130.0);
        LeaseMetric item = LeaseMetrics.newLeaseMetric("x", "y");
        item.setAmount(1131.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

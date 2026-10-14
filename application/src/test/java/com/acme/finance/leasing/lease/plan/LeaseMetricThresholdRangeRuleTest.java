package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMetricThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        LeaseMetricThresholdRangeRule rule = new LeaseMetricThresholdRangeRule(6.6, 1123.5);
        LeaseMetric item = LeaseMetrics.newLeaseMetric("x", "y");
        item.setThreshold(1125.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

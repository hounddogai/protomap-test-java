package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLeaseMetricStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        RollingLeaseMetricStartsAtRangeRule rule = new RollingLeaseMetricStartsAtRangeRule(255, 1000);
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLeaseMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingLeaseMetricRequiredTitleRule rule = new RollingLeaseMetricRequiredTitleRule("rolling lease metric needs an entry");
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

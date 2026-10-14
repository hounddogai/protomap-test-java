package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMetricRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PoolMetricRequiredRegionRule rule = new PoolMetricRequiredRegionRule("pool metric needs an entry");
        PoolMetric item = PoolMetrics.newPoolMetric("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

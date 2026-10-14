package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolMetricRequiredCodeRule rule = new PoolMetricRequiredCodeRule("pool metric needs this field");
        PoolMetric item = PoolMetrics.newPoolMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

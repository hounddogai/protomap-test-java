package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMetricCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        PoolMetricCountryLengthRule rule = new PoolMetricCountryLengthRule(64);
        PoolMetric item = PoolMetrics.newPoolMetric("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

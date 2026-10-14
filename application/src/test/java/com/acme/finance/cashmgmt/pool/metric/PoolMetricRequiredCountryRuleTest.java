package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMetricRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PoolMetricRequiredCountryRule rule = new PoolMetricRequiredCountryRule("pool metric needs an entry");
        PoolMetric item = PoolMetrics.newPoolMetric("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

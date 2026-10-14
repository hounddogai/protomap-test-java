package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPoolMetricRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        SeasonalPoolMetricRequiredChannelRule rule = new SeasonalPoolMetricRequiredChannelRule("seasonal pool metric needs a value");
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

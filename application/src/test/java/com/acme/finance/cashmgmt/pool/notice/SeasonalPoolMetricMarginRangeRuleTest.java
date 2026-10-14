package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPoolMetricMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        SeasonalPoolMetricMarginRangeRule rule = new SeasonalPoolMetricMarginRangeRule(8.7, 789.9);
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("x", "y");
        item.setMargin(791.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPoolMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalPoolMetricRequiredLabelRule rule = new SeasonalPoolMetricRequiredLabelRule("seasonal pool metric needs this field");
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

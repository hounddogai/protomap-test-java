package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalForecastMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalForecastMetricRequiredLabelRule rule = new SeasonalForecastMetricRequiredLabelRule("seasonal forecast metric needs an entry");
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalForecastMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalForecastMetricRequiredCodeRule rule = new SeasonalForecastMetricRequiredCodeRule("seasonal forecast metric needs an entry");
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

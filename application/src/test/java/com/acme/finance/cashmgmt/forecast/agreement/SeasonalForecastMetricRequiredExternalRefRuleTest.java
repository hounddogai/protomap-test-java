package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalForecastMetricRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        SeasonalForecastMetricRequiredExternalRefRule rule = new SeasonalForecastMetricRequiredExternalRefRule("seasonal forecast metric needs a value");
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

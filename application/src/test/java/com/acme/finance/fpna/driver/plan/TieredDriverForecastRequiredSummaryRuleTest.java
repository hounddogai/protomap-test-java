package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverForecastRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        TieredDriverForecastRequiredSummaryRule rule = new TieredDriverForecastRequiredSummaryRule("tiered driver forecast needs a value");
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

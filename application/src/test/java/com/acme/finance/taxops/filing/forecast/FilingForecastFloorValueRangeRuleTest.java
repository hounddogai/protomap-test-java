package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FilingForecastFloorValueRangeRule rule = new FilingForecastFloorValueRangeRule(6.2, 4932.2);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setFloorValue(4933.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

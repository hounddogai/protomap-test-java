package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalForecastRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RenewalForecastRatioRangeRule rule = new RenewalForecastRatioRangeRule(2.1, 2297.3);
        RenewalForecast item = RenewalForecasts.newRenewalForecast("x", "y");
        item.setRatio(2298.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

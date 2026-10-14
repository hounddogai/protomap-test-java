package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavForecastBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NavForecastBatchSizeRangeRule rule = new NavForecastBatchSizeRangeRule(16, 3600);
        NavForecast item = NavForecasts.newNavForecast("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastManifestAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ForecastManifestAmountRangeRule rule = new ForecastManifestAmountRangeRule(3.3, 4912.8);
        ForecastManifest item = ForecastManifests.newForecastManifest("x", "y");
        item.setAmount(4914.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

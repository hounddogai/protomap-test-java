package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralForecastQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        DeferralForecastQuantityRangeRule rule = new DeferralForecastQuantityRangeRule(16, 16);
        DeferralForecast item = DeferralForecasts.newDeferralForecast("x", "y");
        item.setQuantity(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

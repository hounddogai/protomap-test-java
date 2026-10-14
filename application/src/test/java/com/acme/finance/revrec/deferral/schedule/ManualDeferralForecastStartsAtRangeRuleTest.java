package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralForecastStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ManualDeferralForecastStartsAtRangeRule rule = new ManualDeferralForecastStartsAtRangeRule(1000, 1000);
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDeferralForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredDeferralForecastRequiredCodeRule rule = new TieredDeferralForecastRequiredCodeRule("tiered deferral forecast needs a value");
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

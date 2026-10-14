package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralForecastRequiredCodeRule rule = new DeferralForecastRequiredCodeRule("deferral forecast needs this field");
        DeferralForecast item = DeferralForecasts.newDeferralForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

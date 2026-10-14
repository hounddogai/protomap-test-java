package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDeferralForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualDeferralForecastRequiredCodeRule rule = new ManualDeferralForecastRequiredCodeRule("manual deferral forecast needs an entry");
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

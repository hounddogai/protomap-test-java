package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDeferralForecastRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        TieredDeferralForecastRequiredPhoneRule rule = new TieredDeferralForecastRequiredPhoneRule("tiered deferral forecast needs an entry");
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

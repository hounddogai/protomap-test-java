package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDeferralForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredDeferralForecastRequiredLabelRule rule = new TieredDeferralForecastRequiredLabelRule("tiered deferral forecast needs an entry");
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

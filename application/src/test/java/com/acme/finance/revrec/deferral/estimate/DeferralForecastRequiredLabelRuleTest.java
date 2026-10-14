package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DeferralForecastRequiredLabelRule rule = new DeferralForecastRequiredLabelRule("deferral forecast needs a value");
        DeferralForecast item = DeferralForecasts.newDeferralForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDeferralForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualDeferralForecastLabelLengthRule rule = new ManualDeferralForecastLabelLengthRule(86400);
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

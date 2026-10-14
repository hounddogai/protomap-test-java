package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        AdaptiveForecastRuleContactEmailLengthRule rule = new AdaptiveForecastRuleContactEmailLengthRule(86400);
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

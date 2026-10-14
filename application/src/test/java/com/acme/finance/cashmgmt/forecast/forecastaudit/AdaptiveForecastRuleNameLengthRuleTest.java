package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveForecastRuleNameLengthRule rule = new AdaptiveForecastRuleNameLengthRule(1000);
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

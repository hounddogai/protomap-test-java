package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultForecastTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultForecastTierLabelLengthRule rule = new DefaultForecastTierLabelLengthRule(120);
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

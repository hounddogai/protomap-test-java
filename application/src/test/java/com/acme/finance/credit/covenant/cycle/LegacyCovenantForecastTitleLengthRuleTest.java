package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCovenantForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyCovenantForecastTitleLengthRule rule = new LegacyCovenantForecastTitleLengthRule(16);
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

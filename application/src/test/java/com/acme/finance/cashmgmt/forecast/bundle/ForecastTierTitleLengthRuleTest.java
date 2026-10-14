package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ForecastTierTitleLengthRule rule = new ForecastTierTitleLengthRule(32);
        ForecastTier item = ForecastTiers.newForecastTier("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

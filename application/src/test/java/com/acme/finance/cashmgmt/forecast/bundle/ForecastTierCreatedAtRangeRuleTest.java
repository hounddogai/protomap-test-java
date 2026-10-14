package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastTierCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ForecastTierCreatedAtRangeRule rule = new ForecastTierCreatedAtRangeRule(1000, 86400);
        ForecastTier item = ForecastTiers.newForecastTier("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

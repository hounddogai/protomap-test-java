package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastOverrideInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ForecastOverrideInterestRateRangeRule rule = new ForecastOverrideInterestRateRangeRule(3.7, 441.1);
        ForecastOverride item = ForecastOverrides.newForecastOverride("x", "y");
        item.setInterestRate(442.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

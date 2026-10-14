package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRuleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ForecastRuleFxRateRangeRule rule = new ForecastRuleFxRateRangeRule(6.0, 2856.7);
        ForecastRule item = ForecastRules.newForecastRule("x", "y");
        item.setFxRate(2858.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

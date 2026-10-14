package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallForecastCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CapitalCallForecastCeilingRangeRule rule = new CapitalCallForecastCeilingRangeRule(9.6, 2483.1);
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("x", "y");
        item.setCeiling(2484.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

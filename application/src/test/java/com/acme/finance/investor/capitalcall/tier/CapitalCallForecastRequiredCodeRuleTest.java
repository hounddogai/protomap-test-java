package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallForecastRequiredCodeRule rule = new CapitalCallForecastRequiredCodeRule("capital call forecast needs an entry");
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

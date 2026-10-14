package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallForecastRequiredLabelRule rule = new CapitalCallForecastRequiredLabelRule("capital call forecast needs an entry");
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

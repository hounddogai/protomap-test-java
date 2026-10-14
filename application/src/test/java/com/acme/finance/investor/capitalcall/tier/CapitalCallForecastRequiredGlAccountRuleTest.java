package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallForecastRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        CapitalCallForecastRequiredGlAccountRule rule = new CapitalCallForecastRequiredGlAccountRule("capital call forecast needs this field");
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionForecastRequiredCodeRule rule = new CashPositionForecastRequiredCodeRule("cash position forecast needs an entry");
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

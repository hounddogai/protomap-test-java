package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionForecastTitleLengthRule rule = new CashPositionForecastTitleLengthRule(80);
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

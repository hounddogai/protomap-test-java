package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionForecastChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CashPositionForecastChannelLengthRule rule = new CashPositionForecastChannelLengthRule(86400);
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

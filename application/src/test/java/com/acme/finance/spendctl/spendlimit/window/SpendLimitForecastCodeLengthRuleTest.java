package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitForecastCodeLengthRule rule = new SpendLimitForecastCodeLengthRule(64);
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSpendLimitForecastCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        DefaultSpendLimitForecastCurrencyLengthRule rule = new DefaultSpendLimitForecastCurrencyLengthRule(80);
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSpendLimitForecastRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DefaultSpendLimitForecastRequiredCurrencyRule rule = new DefaultSpendLimitForecastRequiredCurrencyRule("default spend limit forecast needs this field");
        DefaultSpendLimitForecast item = DefaultSpendLimitForecasts.newDefaultSpendLimitForecast("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

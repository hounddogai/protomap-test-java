package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SpendLimitForecastRequiredLabelRule rule = new SpendLimitForecastRequiredLabelRule("spend limit forecast needs this field");
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

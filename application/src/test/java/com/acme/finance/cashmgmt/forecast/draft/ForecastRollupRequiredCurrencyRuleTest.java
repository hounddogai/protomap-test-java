package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRollupRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ForecastRollupRequiredCurrencyRule rule = new ForecastRollupRequiredCurrencyRule("forecast rollup needs an entry");
        ForecastRollup item = ForecastRollups.newForecastRollup("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StatutoryReturnForecastRequiredTitleRule rule = new StatutoryReturnForecastRequiredTitleRule("statutory return forecast needs an entry");
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

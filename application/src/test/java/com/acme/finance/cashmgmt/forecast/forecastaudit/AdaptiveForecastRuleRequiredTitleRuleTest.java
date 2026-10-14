package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveForecastRuleRequiredTitleRule rule = new AdaptiveForecastRuleRequiredTitleRule("adaptive forecast rule needs this field");
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

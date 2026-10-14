package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ForecastRuleRequiredTitleRule rule = new ForecastRuleRequiredTitleRule("forecast rule needs a value");
        ForecastRule item = ForecastRules.newForecastRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

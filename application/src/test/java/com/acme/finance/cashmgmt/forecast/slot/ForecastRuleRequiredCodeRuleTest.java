package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastRuleRequiredCodeRule rule = new ForecastRuleRequiredCodeRule("forecast rule needs an entry");
        ForecastRule item = ForecastRules.newForecastRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

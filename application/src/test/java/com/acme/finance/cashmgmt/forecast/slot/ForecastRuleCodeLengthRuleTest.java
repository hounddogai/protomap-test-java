package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastRuleCodeLengthRule rule = new ForecastRuleCodeLengthRule(16);
        ForecastRule item = ForecastRules.newForecastRule("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

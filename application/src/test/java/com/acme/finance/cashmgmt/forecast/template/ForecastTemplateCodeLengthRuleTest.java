package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastTemplateCodeLengthRule rule = new ForecastTemplateCodeLengthRule(64);
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastTemplateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ForecastTemplateRequiredNameRule rule = new ForecastTemplateRequiredNameRule("forecast template needs a value");
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

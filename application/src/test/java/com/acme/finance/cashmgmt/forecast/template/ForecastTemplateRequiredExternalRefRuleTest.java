package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastTemplateRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ForecastTemplateRequiredExternalRefRule rule = new ForecastTemplateRequiredExternalRefRule("forecast template needs an entry");
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateForecastRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateForecastRequiredNameRule rule = new TemplateForecastRequiredNameRule("template forecast needs a value");
        TemplateForecast item = TemplateForecasts.newTemplateForecast("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

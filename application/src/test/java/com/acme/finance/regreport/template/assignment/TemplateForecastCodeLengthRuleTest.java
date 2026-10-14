package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateForecastCodeLengthRule rule = new TemplateForecastCodeLengthRule(3600);
        TemplateForecast item = TemplateForecasts.newTemplateForecast("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

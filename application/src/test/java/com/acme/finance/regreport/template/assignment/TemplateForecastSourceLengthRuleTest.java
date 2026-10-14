package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateForecastSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TemplateForecastSourceLengthRule rule = new TemplateForecastSourceLengthRule(80);
        TemplateForecast item = TemplateForecasts.newTemplateForecast("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

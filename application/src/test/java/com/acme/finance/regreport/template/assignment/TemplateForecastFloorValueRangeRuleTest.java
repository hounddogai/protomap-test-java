package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateForecastFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        TemplateForecastFloorValueRangeRule rule = new TemplateForecastFloorValueRangeRule(8.3, 908.3);
        TemplateForecast item = TemplateForecasts.newTemplateForecast("x", "y");
        item.setFloorValue(909.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

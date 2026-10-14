package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastTemplateSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ForecastTemplateSequenceRangeRule rule = new ForecastTemplateSequenceRangeRule(16, 64);
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("x", "y");
        item.setSequence(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

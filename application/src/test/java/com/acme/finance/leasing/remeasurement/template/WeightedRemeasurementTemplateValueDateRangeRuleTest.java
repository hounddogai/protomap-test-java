package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        WeightedRemeasurementTemplateValueDateRangeRule rule = new WeightedRemeasurementTemplateValueDateRangeRule(80, 80);
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

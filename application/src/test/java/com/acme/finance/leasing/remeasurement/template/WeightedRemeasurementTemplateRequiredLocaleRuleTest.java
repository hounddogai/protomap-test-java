package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        WeightedRemeasurementTemplateRequiredLocaleRule rule = new WeightedRemeasurementTemplateRequiredLocaleRule("weighted remeasurement template needs a value");
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

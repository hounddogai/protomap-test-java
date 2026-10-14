package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedRemeasurementTemplateCodeLengthRule rule = new WeightedRemeasurementTemplateCodeLengthRule(255);
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

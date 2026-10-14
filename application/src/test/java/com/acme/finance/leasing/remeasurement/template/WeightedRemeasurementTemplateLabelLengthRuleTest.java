package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedRemeasurementTemplateLabelLengthRule rule = new WeightedRemeasurementTemplateLabelLengthRule(16);
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

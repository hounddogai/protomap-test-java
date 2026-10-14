package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        WeightedRemeasurementTemplateRevisionRangeRule rule = new WeightedRemeasurementTemplateRevisionRangeRule(1000, 3600);
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackRemeasurementTemplateRequiredLabelRule rule = new FallbackRemeasurementTemplateRequiredLabelRule("fallback remeasurement template needs this field");
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

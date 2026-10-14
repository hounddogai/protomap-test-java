package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementTemplateRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        FallbackRemeasurementTemplateRequiredDescriptionRule rule = new FallbackRemeasurementTemplateRequiredDescriptionRule(
                "fallback remeasurement template needs a value");
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

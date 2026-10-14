package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedExposureTemplateRequiredLabelRule rule = new WeightedExposureTemplateRequiredLabelRule("weighted exposure template needs a value");
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

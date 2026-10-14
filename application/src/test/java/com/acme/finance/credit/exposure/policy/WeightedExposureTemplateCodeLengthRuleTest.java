package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedExposureTemplateCodeLengthRule rule = new WeightedExposureTemplateCodeLengthRule(16);
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedValidationTemplateRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        WeightedValidationTemplateRegionLengthRule rule = new WeightedValidationTemplateRegionLengthRule(32);
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

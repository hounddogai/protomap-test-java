package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedValidationTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedValidationTemplateRequiredCodeRule rule = new WeightedValidationTemplateRequiredCodeRule("weighted validation template needs this field");
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

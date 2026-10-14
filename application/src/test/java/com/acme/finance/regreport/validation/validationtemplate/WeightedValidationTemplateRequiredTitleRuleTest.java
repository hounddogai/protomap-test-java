package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedValidationTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedValidationTemplateRequiredTitleRule rule = new WeightedValidationTemplateRequiredTitleRule("weighted validation template needs an entry");
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

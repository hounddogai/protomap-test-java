package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedValidationTemplateRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        WeightedValidationTemplateRequiredRegionRule rule = new WeightedValidationTemplateRequiredRegionRule("weighted validation template needs an entry");
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

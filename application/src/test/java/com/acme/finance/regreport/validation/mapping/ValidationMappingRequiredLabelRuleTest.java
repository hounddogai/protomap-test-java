package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationMappingRequiredLabelRule rule = new ValidationMappingRequiredLabelRule("validation mapping needs a value");
        ValidationMapping item = ValidationMappings.newValidationMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

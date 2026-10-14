package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationMappingRequiredCodeRule rule = new ValidationMappingRequiredCodeRule("validation mapping needs this field");
        ValidationMapping item = ValidationMappings.newValidationMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationMappingCodeLengthRule rule = new ValidationMappingCodeLengthRule(3600);
        ValidationMapping item = ValidationMappings.newValidationMapping("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

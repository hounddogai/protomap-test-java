package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationMappingLabelLengthRule rule = new ValidationMappingLabelLengthRule(1000);
        ValidationMapping item = ValidationMappings.newValidationMapping("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

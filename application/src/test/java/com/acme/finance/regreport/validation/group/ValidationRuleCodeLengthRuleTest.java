package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationRuleCodeLengthRule rule = new ValidationRuleCodeLengthRule(80);
        ValidationRule item = ValidationRules.newValidationRule("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

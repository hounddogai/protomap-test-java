package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationExceptionRequiredCodeRule rule = new ValidationExceptionRequiredCodeRule("validation exception needs a value");
        ValidationException item = ValidationExceptions.newValidationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

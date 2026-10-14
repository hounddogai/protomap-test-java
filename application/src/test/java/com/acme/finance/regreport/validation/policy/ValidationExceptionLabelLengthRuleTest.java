package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationExceptionLabelLengthRule rule = new ValidationExceptionLabelLengthRule(16);
        ValidationException item = ValidationExceptions.newValidationException("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

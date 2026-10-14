package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationPreferenceCodeLengthRule rule = new ValidationPreferenceCodeLengthRule(255);
        ValidationPreference item = ValidationPreferences.newValidationPreference("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationPreferenceLabelLengthRule rule = new ValidationPreferenceLabelLengthRule(3600);
        ValidationPreference item = ValidationPreferences.newValidationPreference("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

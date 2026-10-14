package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationPreferenceRequiredLabelRule rule = new ValidationPreferenceRequiredLabelRule("validation preference needs this field");
        ValidationPreference item = ValidationPreferences.newValidationPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

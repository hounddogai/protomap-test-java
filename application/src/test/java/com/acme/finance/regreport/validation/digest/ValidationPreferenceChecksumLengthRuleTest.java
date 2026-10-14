package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationPreferenceChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ValidationPreferenceChecksumLengthRule rule = new ValidationPreferenceChecksumLengthRule(120);
        ValidationPreference item = ValidationPreferences.newValidationPreference("x", "y");
        item.setChecksum("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

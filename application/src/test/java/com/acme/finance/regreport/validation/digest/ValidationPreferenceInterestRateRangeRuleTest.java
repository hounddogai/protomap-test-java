package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationPreferenceInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ValidationPreferenceInterestRateRangeRule rule = new ValidationPreferenceInterestRateRangeRule(1.9, 3306.0);
        ValidationPreference item = ValidationPreferences.newValidationPreference("x", "y");
        item.setInterestRate(3307.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

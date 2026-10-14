package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationProfileAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ValidationProfileAmountRangeRule rule = new ValidationProfileAmountRangeRule(5.9, 2179.1);
        ValidationProfile item = ValidationProfiles.newValidationProfile("x", "y");
        item.setAmount(2180.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

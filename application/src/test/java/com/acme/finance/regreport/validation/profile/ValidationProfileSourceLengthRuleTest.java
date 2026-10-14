package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProfileSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ValidationProfileSourceLengthRule rule = new ValidationProfileSourceLengthRule(120);
        ValidationProfile item = ValidationProfiles.newValidationProfile("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

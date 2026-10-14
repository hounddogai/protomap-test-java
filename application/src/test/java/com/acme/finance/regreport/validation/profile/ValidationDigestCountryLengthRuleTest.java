package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationDigestCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ValidationDigestCountryLengthRule rule = new ValidationDigestCountryLengthRule(80);
        ValidationDigest item = ValidationDigests.newValidationDigest("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

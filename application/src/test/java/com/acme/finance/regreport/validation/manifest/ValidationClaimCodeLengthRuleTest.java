package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationClaimCodeLengthRule rule = new ValidationClaimCodeLengthRule(16);
        ValidationClaim item = ValidationClaims.newValidationClaim("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

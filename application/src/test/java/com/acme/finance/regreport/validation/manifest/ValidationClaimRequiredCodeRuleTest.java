package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationClaimRequiredCodeRule rule = new ValidationClaimRequiredCodeRule("validation claim needs this field");
        ValidationClaim item = ValidationClaims.newValidationClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

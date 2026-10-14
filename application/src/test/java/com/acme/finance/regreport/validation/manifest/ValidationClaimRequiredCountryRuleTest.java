package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationClaimRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ValidationClaimRequiredCountryRule rule = new ValidationClaimRequiredCountryRule("validation claim needs an entry");
        ValidationClaim item = ValidationClaims.newValidationClaim("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

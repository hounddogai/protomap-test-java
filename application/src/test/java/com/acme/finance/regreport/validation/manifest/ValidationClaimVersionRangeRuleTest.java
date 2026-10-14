package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationClaimVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ValidationClaimVersionRangeRule rule = new ValidationClaimVersionRangeRule(255, 3600);
        ValidationClaim item = ValidationClaims.newValidationClaim("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

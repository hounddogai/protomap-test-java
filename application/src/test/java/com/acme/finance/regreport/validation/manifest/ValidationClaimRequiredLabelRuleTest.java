package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationClaimRequiredLabelRule rule = new ValidationClaimRequiredLabelRule("validation claim needs an entry");
        ValidationClaim item = ValidationClaims.newValidationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

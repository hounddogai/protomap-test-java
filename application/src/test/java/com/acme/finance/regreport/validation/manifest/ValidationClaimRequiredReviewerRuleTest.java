package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationClaimRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ValidationClaimRequiredReviewerRule rule = new ValidationClaimRequiredReviewerRule("validation claim needs an entry");
        ValidationClaim item = ValidationClaims.newValidationClaim("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

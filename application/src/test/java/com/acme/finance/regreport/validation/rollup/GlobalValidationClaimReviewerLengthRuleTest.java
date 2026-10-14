package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        GlobalValidationClaimReviewerLengthRule rule = new GlobalValidationClaimReviewerLengthRule(16);
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("x", "y");
        item.setReviewer("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

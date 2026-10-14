package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        GlobalValidationClaimRevisionRangeRule rule = new GlobalValidationClaimRevisionRangeRule(16, 255);
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalValidationClaimCodeLengthRule rule = new GlobalValidationClaimCodeLengthRule(32);
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

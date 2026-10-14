package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledValidationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledValidationClaimCodeLengthRule rule = new ScheduledValidationClaimCodeLengthRule(255);
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

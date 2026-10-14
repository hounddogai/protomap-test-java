package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledValidationClaimExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ScheduledValidationClaimExternalRefLengthRule rule = new ScheduledValidationClaimExternalRefLengthRule(3600);
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

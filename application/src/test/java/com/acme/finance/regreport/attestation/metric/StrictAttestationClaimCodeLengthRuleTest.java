package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictAttestationClaimCodeLengthRule rule = new StrictAttestationClaimCodeLengthRule(80);
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

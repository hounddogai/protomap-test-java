package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictAttestationClaimNameLengthRule rule = new StrictAttestationClaimNameLengthRule(1000);
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

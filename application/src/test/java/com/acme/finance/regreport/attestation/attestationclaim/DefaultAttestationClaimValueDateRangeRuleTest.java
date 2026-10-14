package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationClaimValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        DefaultAttestationClaimValueDateRangeRule rule = new DefaultAttestationClaimValueDateRangeRule(16, 1000);
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAttestationClaimCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        DefaultAttestationClaimCostCenterLengthRule rule = new DefaultAttestationClaimCostCenterLengthRule(3600);
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

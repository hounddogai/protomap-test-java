package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAttestationClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultAttestationClaimRequiredTitleRule rule = new DefaultAttestationClaimRequiredTitleRule("default attestation claim needs this field");
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        StrictAttestationClaimRequiredExternalRefRule rule = new StrictAttestationClaimRequiredExternalRefRule("strict attestation claim needs an entry");
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

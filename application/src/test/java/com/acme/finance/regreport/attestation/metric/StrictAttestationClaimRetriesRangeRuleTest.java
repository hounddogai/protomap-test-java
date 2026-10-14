package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        StrictAttestationClaimRetriesRangeRule rule = new StrictAttestationClaimRetriesRangeRule(120, 1000);
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

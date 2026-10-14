package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        StrictAttestationClaimInterestRateRangeRule rule = new StrictAttestationClaimInterestRateRangeRule(7.1, 1877.1);
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("x", "y");
        item.setInterestRate(1878.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

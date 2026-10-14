package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        AdaptiveAttestationDigestLimitRangeRule rule = new AdaptiveAttestationDigestLimitRangeRule(32, 120);
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

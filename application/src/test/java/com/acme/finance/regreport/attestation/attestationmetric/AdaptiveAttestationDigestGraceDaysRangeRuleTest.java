package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        AdaptiveAttestationDigestGraceDaysRangeRule rule = new AdaptiveAttestationDigestGraceDaysRangeRule(80, 120);
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

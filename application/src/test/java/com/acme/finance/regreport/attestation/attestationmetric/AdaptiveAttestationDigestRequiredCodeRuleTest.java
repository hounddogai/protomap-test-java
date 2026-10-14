package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveAttestationDigestRequiredCodeRule rule = new AdaptiveAttestationDigestRequiredCodeRule("adaptive attestation digest needs this field");
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

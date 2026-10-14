package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveAttestationDigestRequiredTitleRule rule = new AdaptiveAttestationDigestRequiredTitleRule("adaptive attestation digest needs an entry");
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

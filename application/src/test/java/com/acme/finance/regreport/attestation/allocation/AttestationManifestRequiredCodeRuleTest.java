package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationManifestRequiredCodeRule rule = new AttestationManifestRequiredCodeRule("attestation manifest needs an entry");
        AttestationManifest item = AttestationManifests.newAttestationManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

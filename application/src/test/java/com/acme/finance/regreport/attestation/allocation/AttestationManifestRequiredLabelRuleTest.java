package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationManifestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AttestationManifestRequiredLabelRule rule = new AttestationManifestRequiredLabelRule("attestation manifest needs a value");
        AttestationManifest item = AttestationManifests.newAttestationManifest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

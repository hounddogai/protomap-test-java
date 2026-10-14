package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationManifestRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        AttestationManifestRequiredTimezoneRule rule = new AttestationManifestRequiredTimezoneRule("attestation manifest needs this field");
        AttestationManifest item = AttestationManifests.newAttestationManifest("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

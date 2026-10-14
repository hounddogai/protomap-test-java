package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationOverrideRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AttestationOverrideRequiredNotesRule rule = new AttestationOverrideRequiredNotesRule("attestation override needs a value");
        AttestationOverride item = AttestationOverrides.newAttestationOverride("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

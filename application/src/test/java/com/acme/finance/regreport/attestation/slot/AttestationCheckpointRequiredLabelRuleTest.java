package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AttestationCheckpointRequiredLabelRule rule = new AttestationCheckpointRequiredLabelRule("attestation checkpoint needs an entry");
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationCheckpointRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        AttestationCheckpointRequiredGlAccountRule rule = new AttestationCheckpointRequiredGlAccountRule("attestation checkpoint needs an entry");
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

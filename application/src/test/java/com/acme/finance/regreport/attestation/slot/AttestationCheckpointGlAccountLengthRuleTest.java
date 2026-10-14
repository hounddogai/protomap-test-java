package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationCheckpointGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        AttestationCheckpointGlAccountLengthRule rule = new AttestationCheckpointGlAccountLengthRule(80);
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

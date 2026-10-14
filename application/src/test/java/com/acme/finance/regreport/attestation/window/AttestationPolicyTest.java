package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationPolicyTest {
    @Test
    void startsInNew() {
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        assertEquals(AttestationPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        try {
            item.moveTo(AttestationPolicyStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationPolicyStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        item.setStatus(AttestationPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationPolicyStatus.NEW), "move");
    }
}

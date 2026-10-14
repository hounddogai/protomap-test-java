package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationTargetTest {
    @Test
    void startsInNew() {
        AttestationTarget item = AttestationTargets.newAttestationTarget("code-212", "title-667");
        assertEquals(AttestationTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AttestationTarget item = AttestationTargets.newAttestationTarget("code-212", "title-667");
        try {
            item.moveTo(AttestationTargetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationTargetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationTarget item = AttestationTargets.newAttestationTarget("code-212", "title-667");
        item.setStatus(AttestationTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationTargetStatus.NEW), "move");
    }
}

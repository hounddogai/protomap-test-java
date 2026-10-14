package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationCheckpointTest {
    @Test
    void startsInNew() {
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("code-26", "label-135");
        assertEquals(AttestationCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("code-26", "label-135");
        try {
            item.moveTo(AttestationCheckpointStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationCheckpointStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("code-26", "label-135");
        item.setStatus(AttestationCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationCheckpointStatus.NEW), "move");
    }
}

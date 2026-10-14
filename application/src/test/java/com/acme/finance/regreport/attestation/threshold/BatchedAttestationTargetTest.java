package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetTest {
    @Test
    void startsInIdle() {
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("code-620", "label-306");
        assertEquals(BatchedAttestationTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("code-620", "label-306");
        try {
            item.moveTo(BatchedAttestationTargetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAttestationTargetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("code-620", "label-306");
        item.setStatus(BatchedAttestationTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAttestationTargetStatus.IDLE), "move");
    }
}

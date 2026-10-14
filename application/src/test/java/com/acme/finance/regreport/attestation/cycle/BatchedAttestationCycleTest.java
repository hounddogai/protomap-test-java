package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationCycleTest {
    @Test
    void startsInOpen() {
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("code-619", "label-173");
        assertEquals(BatchedAttestationCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("code-619", "label-173");
        try {
            item.moveTo(BatchedAttestationCycleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAttestationCycleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("code-619", "label-173");
        item.setStatus(BatchedAttestationCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAttestationCycleStatus.OPEN), "move");
    }
}

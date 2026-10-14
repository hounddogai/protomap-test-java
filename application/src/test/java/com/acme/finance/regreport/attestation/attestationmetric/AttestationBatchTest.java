package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationBatchTest {
    @Test
    void startsInProposed() {
        AttestationBatch item = AttestationBatches.newAttestationBatch("code-134", "name-627");
        assertEquals(AttestationBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AttestationBatch item = AttestationBatches.newAttestationBatch("code-134", "name-627");
        try {
            item.moveTo(AttestationBatchStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationBatchStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationBatch item = AttestationBatches.newAttestationBatch("code-134", "name-627");
        item.setStatus(AttestationBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationBatchStatus.PROPOSED), "move");
    }
}

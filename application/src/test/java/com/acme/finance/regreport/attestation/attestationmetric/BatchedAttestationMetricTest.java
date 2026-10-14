package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricTest {
    @Test
    void startsInNew() {
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("code-131", "label-225");
        assertEquals(BatchedAttestationMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("code-131", "label-225");
        try {
            item.moveTo(BatchedAttestationMetricStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAttestationMetricStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("code-131", "label-225");
        item.setStatus(BatchedAttestationMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAttestationMetricStatus.NEW), "move");
    }
}

package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLeasePolicyTest {
    @Test
    void startsInIdle() {
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("code-661", "label-194");
        assertEquals(BatchedLeasePolicyStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("code-661", "label-194");
        try {
            item.moveTo(BatchedLeasePolicyStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedLeasePolicyStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("code-661", "label-194");
        item.setStatus(BatchedLeasePolicyStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedLeasePolicyStatus.IDLE), "move");
    }
}

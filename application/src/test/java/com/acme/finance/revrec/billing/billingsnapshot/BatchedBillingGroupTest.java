package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedBillingGroupTest {
    @Test
    void startsInIdle() {
        BatchedBillingGroup item = BatchedBillingGroups.newBatchedBillingGroup("code-117", "label-172");
        assertEquals(BatchedBillingGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        BatchedBillingGroup item = BatchedBillingGroups.newBatchedBillingGroup("code-117", "label-172");
        try {
            item.moveTo(BatchedBillingGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedBillingGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedBillingGroup item = BatchedBillingGroups.newBatchedBillingGroup("code-117", "label-172");
        item.setStatus(BatchedBillingGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedBillingGroupStatus.IDLE), "move");
    }
}

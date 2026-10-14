package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalBatchTest {
    @Test
    void startsInRequested() {
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        assertEquals(RenewalBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        try {
            item.moveTo(RenewalBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        item.setStatus(RenewalBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalBatchStatus.REQUESTED), "move");
    }
}

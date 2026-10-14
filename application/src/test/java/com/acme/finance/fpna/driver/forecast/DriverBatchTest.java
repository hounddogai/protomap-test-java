package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBatchTest {
    @Test
    void startsInProposed() {
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        assertEquals(DriverBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        try {
            item.moveTo(DriverBatchStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverBatchStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        item.setStatus(DriverBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverBatchStatus.PROPOSED), "move");
    }
}

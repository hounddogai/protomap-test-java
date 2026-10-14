package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBatchTest {
    @Test
    void startsInRequested() {
        NavBatch item = NavBatches.newNavBatch("code-124", "label-459");
        assertEquals(NavBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        NavBatch item = NavBatches.newNavBatch("code-124", "label-459");
        try {
            item.moveTo(NavBatchStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavBatchStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavBatch item = NavBatches.newNavBatch("code-124", "label-459");
        item.setStatus(NavBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavBatchStatus.REQUESTED), "move");
    }
}

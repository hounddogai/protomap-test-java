package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepBatchTest {
    @Test
    void startsInOpen() {
        TieredSweepBatch item = TieredSweepBatches.newTieredSweepBatch("code-938", "name-955");
        assertEquals(TieredSweepBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        TieredSweepBatch item = TieredSweepBatches.newTieredSweepBatch("code-938", "name-955");
        try {
            item.moveTo(TieredSweepBatchStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSweepBatchStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredSweepBatch item = TieredSweepBatches.newTieredSweepBatch("code-938", "name-955");
        item.setStatus(TieredSweepBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSweepBatchStatus.OPEN), "move");
    }
}

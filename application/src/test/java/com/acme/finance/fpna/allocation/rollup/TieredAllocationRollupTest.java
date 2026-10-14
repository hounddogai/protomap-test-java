package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAllocationRollupTest {
    @Test
    void startsInNew() {
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("code-748", "label-405");
        assertEquals(TieredAllocationRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("code-748", "label-405");
        try {
            item.moveTo(TieredAllocationRollupStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAllocationRollupStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("code-748", "label-405");
        item.setStatus(TieredAllocationRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAllocationRollupStatus.NEW), "move");
    }
}

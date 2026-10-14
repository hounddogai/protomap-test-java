package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPeriodCloseRollupTest {
    @Test
    void startsInNew() {
        FallbackPeriodCloseRollup item = FallbackPeriodCloseRollups.newFallbackPeriodCloseRollup("code-870", "label-671");
        assertEquals(FallbackPeriodCloseRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        FallbackPeriodCloseRollup item = FallbackPeriodCloseRollups.newFallbackPeriodCloseRollup("code-870", "label-671");
        try {
            item.moveTo(FallbackPeriodCloseRollupStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPeriodCloseRollupStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackPeriodCloseRollup item = FallbackPeriodCloseRollups.newFallbackPeriodCloseRollup("code-870", "label-671");
        item.setStatus(FallbackPeriodCloseRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPeriodCloseRollupStatus.NEW), "move");
    }
}

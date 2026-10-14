package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPoolThresholdTest {
    @Test
    void startsInPlanned() {
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        assertEquals(LenientPoolThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        try {
            item.moveTo(LenientPoolThresholdStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPoolThresholdStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        item.setStatus(LenientPoolThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPoolThresholdStatus.PLANNED), "move");
    }
}

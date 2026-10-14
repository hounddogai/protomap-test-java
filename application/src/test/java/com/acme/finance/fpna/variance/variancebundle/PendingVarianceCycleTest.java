package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleTest {
    @Test
    void startsInRequested() {
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("code-799", "title-323");
        assertEquals(PendingVarianceCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("code-799", "title-323");
        try {
            item.moveTo(PendingVarianceCycleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingVarianceCycleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("code-799", "title-323");
        item.setStatus(PendingVarianceCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingVarianceCycleStatus.REQUESTED), "move");
    }
}

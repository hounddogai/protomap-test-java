package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCheckpointTest {
    @Test
    void startsInPlanned() {
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        assertEquals(NavCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        try {
            item.moveTo(NavCheckpointStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavCheckpointStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        item.setStatus(NavCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavCheckpointStatus.PLANNED), "move");
    }
}

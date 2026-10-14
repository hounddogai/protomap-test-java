package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingCheckpointTest {
    @Test
    void startsInNew() {
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("code-400", "name-62");
        assertEquals(WithholdingCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("code-400", "name-62");
        try {
            item.moveTo(WithholdingCheckpointStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingCheckpointStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("code-400", "name-62");
        item.setStatus(WithholdingCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingCheckpointStatus.NEW), "move");
    }
}

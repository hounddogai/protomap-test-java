package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachCheckpointTest {
    @Test
    void startsInNew() {
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("code-408", "title-887");
        assertEquals(LimitBreachCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("code-408", "title-887");
        try {
            item.moveTo(LimitBreachCheckpointStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachCheckpointStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("code-408", "title-887");
        item.setStatus(LimitBreachCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachCheckpointStatus.NEW), "move");
    }
}

package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualCheckpointTest {
    @Test
    void startsInCreated() {
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("code-790", "name-158");
        assertEquals(AccrualCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("code-790", "name-158");
        try {
            item.moveTo(AccrualCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("code-790", "name-158");
        item.setStatus(AccrualCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualCheckpointStatus.CREATED), "move");
    }
}

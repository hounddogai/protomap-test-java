package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointTest {
    @Test
    void startsInCreated() {
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("code-774", "name-264");
        assertEquals(GlobalAllocationCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("code-774", "name-264");
        try {
            item.moveTo(GlobalAllocationCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAllocationCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("code-774", "name-264");
        item.setStatus(GlobalAllocationCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAllocationCheckpointStatus.CREATED), "move");
    }
}

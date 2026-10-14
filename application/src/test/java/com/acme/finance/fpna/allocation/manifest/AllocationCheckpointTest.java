package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationCheckpointTest {
    @Test
    void startsInOpen() {
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("code-193", "title-587");
        assertEquals(AllocationCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("code-193", "title-587");
        try {
            item.moveTo(AllocationCheckpointStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationCheckpointStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("code-193", "title-587");
        item.setStatus(AllocationCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationCheckpointStatus.OPEN), "move");
    }
}

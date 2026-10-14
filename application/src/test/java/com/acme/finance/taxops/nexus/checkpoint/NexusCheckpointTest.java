package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusCheckpointTest {
    @Test
    void startsInOpen() {
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("code-871", "name-887");
        assertEquals(NexusCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("code-871", "name-887");
        try {
            item.moveTo(NexusCheckpointStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusCheckpointStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("code-871", "name-887");
        item.setStatus(NexusCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusCheckpointStatus.OPEN), "move");
    }
}

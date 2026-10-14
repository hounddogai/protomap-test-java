package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointTest {
    @Test
    void startsInDraft() {
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("code-734", "label-81");
        assertEquals(AdaptiveEliminationCheckpointStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("code-734", "label-81");
        try {
            item.moveTo(AdaptiveEliminationCheckpointStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveEliminationCheckpointStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("code-734", "label-81");
        item.setStatus(AdaptiveEliminationCheckpointStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveEliminationCheckpointStatus.DRAFT), "move");
    }
}

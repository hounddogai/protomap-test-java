package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointTest {
    @Test
    void startsInDraft() {
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        assertEquals(PendingHeadcountPlanCheckpointStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        try {
            item.moveTo(PendingHeadcountPlanCheckpointStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingHeadcountPlanCheckpointStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        item.setStatus(PendingHeadcountPlanCheckpointStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingHeadcountPlanCheckpointStatus.DRAFT), "move");
    }
}

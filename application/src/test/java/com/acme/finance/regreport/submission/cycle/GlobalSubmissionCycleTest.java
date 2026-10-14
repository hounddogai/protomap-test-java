package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleTest {
    @Test
    void startsInDraft() {
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        assertEquals(GlobalSubmissionCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        try {
            item.moveTo(GlobalSubmissionCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSubmissionCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        item.setStatus(GlobalSubmissionCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSubmissionCycleStatus.DRAFT), "move");
    }
}

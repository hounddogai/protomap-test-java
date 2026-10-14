package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleTest {
    @Test
    void startsInIdle() {
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        assertEquals(WeightedSubmissionCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        try {
            item.moveTo(WeightedSubmissionCycleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSubmissionCycleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        item.setStatus(WeightedSubmissionCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSubmissionCycleStatus.IDLE), "move");
    }
}

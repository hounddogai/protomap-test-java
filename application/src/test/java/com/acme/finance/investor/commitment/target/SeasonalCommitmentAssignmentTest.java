package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentTest {
    @Test
    void startsInNew() {
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        assertEquals(SeasonalCommitmentAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        try {
            item.moveTo(SeasonalCommitmentAssignmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCommitmentAssignmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        item.setStatus(SeasonalCommitmentAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCommitmentAssignmentStatus.NEW), "move");
    }
}

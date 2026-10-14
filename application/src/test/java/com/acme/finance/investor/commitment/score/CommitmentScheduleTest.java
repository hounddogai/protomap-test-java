package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentScheduleTest {
    @Test
    void startsInCreated() {
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("code-835", "label-463");
        assertEquals(CommitmentScheduleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("code-835", "label-463");
        try {
            item.moveTo(CommitmentScheduleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentScheduleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("code-835", "label-463");
        item.setStatus(CommitmentScheduleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentScheduleStatus.CREATED), "move");
    }
}

package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleTest {
    @Test
    void startsInPlanned() {
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        assertEquals(PrimaryCommitmentScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        try {
            item.moveTo(PrimaryCommitmentScheduleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCommitmentScheduleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        item.setStatus(PrimaryCommitmentScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCommitmentScheduleStatus.PLANNED), "move");
    }
}

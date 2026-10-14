package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleCheckpointTest {
    @Test
    void startsInProposed() {
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("code-373", "label-819");
        assertEquals(ScheduleCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("code-373", "label-819");
        try {
            item.moveTo(ScheduleCheckpointStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleCheckpointStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("code-373", "label-819");
        item.setStatus(ScheduleCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleCheckpointStatus.PROPOSED), "move");
    }
}

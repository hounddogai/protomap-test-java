package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScheduleCheckpointTest {
    @Test
    void startsInPlanned() {
        RegionalScheduleCheckpoint item = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint("code-883", "title-803");
        assertEquals(RegionalScheduleCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RegionalScheduleCheckpoint item = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint("code-883", "title-803");
        try {
            item.moveTo(RegionalScheduleCheckpointStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalScheduleCheckpointStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalScheduleCheckpoint item = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint("code-883", "title-803");
        item.setStatus(RegionalScheduleCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalScheduleCheckpointStatus.PLANNED), "move");
    }
}

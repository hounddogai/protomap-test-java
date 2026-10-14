package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleScoreTest {
    @Test
    void startsInRequested() {
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        assertEquals(ScheduleScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        try {
            item.moveTo(ScheduleScoreStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleScoreStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        item.setStatus(ScheduleScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleScoreStatus.REQUESTED), "move");
    }
}

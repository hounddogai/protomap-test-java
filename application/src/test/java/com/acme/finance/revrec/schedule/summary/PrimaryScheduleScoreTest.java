package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryScheduleScoreTest {
    @Test
    void startsInCreated() {
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        assertEquals(PrimaryScheduleScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        try {
            item.moveTo(PrimaryScheduleScoreStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryScheduleScoreStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        item.setStatus(PrimaryScheduleScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryScheduleScoreStatus.CREATED), "move");
    }
}

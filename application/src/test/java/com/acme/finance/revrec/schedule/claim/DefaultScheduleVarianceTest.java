package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScheduleVarianceTest {
    @Test
    void startsInPlanned() {
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("code-480", "title-549");
        assertEquals(DefaultScheduleVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("code-480", "title-549");
        try {
            item.moveTo(DefaultScheduleVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultScheduleVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("code-480", "title-549");
        item.setStatus(DefaultScheduleVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultScheduleVarianceStatus.PLANNED), "move");
    }
}

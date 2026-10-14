package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseWindowTest {
    @Test
    void startsInIdle() {
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("code-779", "name-96");
        assertEquals(PeriodCloseWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("code-779", "name-96");
        try {
            item.moveTo(PeriodCloseWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("code-779", "name-96");
        item.setStatus(PeriodCloseWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseWindowStatus.IDLE), "move");
    }
}

package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowTest {
    @Test
    void startsInNew() {
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        assertEquals(PrimaryCreditLineWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        try {
            item.moveTo(PrimaryCreditLineWindowStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCreditLineWindowStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        item.setStatus(PrimaryCreditLineWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCreditLineWindowStatus.NEW), "move");
    }
}

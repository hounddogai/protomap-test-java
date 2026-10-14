package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAccrualWindowTest {
    @Test
    void startsInNew() {
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("code-571", "name-786");
        assertEquals(RollingAccrualWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("code-571", "name-786");
        try {
            item.moveTo(RollingAccrualWindowStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingAccrualWindowStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("code-571", "name-786");
        item.setStatus(RollingAccrualWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingAccrualWindowStatus.NEW), "move");
    }
}

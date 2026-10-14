package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualWindowTest {
    @Test
    void startsInNew() {
        AccrualWindow item = AccrualWindows.newAccrualWindow("code-344", "title-906");
        assertEquals(AccrualWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        AccrualWindow item = AccrualWindows.newAccrualWindow("code-344", "title-906");
        try {
            item.moveTo(AccrualWindowStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualWindowStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualWindow item = AccrualWindows.newAccrualWindow("code-344", "title-906");
        item.setStatus(AccrualWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualWindowStatus.NEW), "move");
    }
}

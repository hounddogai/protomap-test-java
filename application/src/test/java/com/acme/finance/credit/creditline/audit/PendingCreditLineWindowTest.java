package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowTest {
    @Test
    void startsInPlanned() {
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("code-500", "title-521");
        assertEquals(PendingCreditLineWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("code-500", "title-521");
        try {
            item.moveTo(PendingCreditLineWindowStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCreditLineWindowStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("code-500", "title-521");
        item.setStatus(PendingCreditLineWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCreditLineWindowStatus.PLANNED), "move");
    }
}

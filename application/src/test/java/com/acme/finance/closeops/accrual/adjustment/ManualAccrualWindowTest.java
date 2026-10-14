package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAccrualWindowTest {
    @Test
    void startsInProposed() {
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("code-638", "label-834");
        assertEquals(ManualAccrualWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("code-638", "label-834");
        try {
            item.moveTo(ManualAccrualWindowStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAccrualWindowStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("code-638", "label-834");
        item.setStatus(ManualAccrualWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAccrualWindowStatus.PROPOSED), "move");
    }
}

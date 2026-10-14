package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingWindowTest {
    @Test
    void startsInDraft() {
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        assertEquals(BillingWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        try {
            item.moveTo(BillingWindowStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingWindowStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        item.setStatus(BillingWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingWindowStatus.DRAFT), "move");
    }
}

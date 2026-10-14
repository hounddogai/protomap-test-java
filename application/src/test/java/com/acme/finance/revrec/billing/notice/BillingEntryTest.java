package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingEntryTest {
    @Test
    void startsInIdle() {
        BillingEntry item = BillingEntries.newBillingEntry("code-189", "label-690");
        assertEquals(BillingEntryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BillingEntry item = BillingEntries.newBillingEntry("code-189", "label-690");
        try {
            item.moveTo(BillingEntryStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingEntryStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BillingEntry item = BillingEntries.newBillingEntry("code-189", "label-690");
        item.setStatus(BillingEntryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingEntryStatus.IDLE), "move");
    }
}

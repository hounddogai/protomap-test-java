package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFundSlotTest {
    @Test
    void startsInNew() {
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        assertEquals(PendingFundSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        try {
            item.moveTo(PendingFundSlotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingFundSlotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        item.setStatus(PendingFundSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingFundSlotStatus.NEW), "move");
    }
}

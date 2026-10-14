package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSlotTest {
    @Test
    void startsInRequested() {
        DeferralSlot item = DeferralSlots.newDeferralSlot("code-982", "title-709");
        assertEquals(DeferralSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        DeferralSlot item = DeferralSlots.newDeferralSlot("code-982", "title-709");
        try {
            item.moveTo(DeferralSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DeferralSlot item = DeferralSlots.newDeferralSlot("code-982", "title-709");
        item.setStatus(DeferralSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralSlotStatus.REQUESTED), "move");
    }
}

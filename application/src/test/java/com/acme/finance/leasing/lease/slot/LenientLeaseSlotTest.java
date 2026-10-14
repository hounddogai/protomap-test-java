package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotTest {
    @Test
    void startsInDraft() {
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("code-535", "title-718");
        assertEquals(LenientLeaseSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("code-535", "title-718");
        try {
            item.moveTo(LenientLeaseSlotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientLeaseSlotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("code-535", "title-718");
        item.setStatus(LenientLeaseSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientLeaseSlotStatus.DRAFT), "move");
    }
}

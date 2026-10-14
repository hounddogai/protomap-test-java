package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseSlotTest {
    @Test
    void startsInRequested() {
        LeaseSlot item = LeaseSlots.newLeaseSlot("code-986", "label-65");
        assertEquals(LeaseSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LeaseSlot item = LeaseSlots.newLeaseSlot("code-986", "label-65");
        try {
            item.moveTo(LeaseSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LeaseSlot item = LeaseSlots.newLeaseSlot("code-986", "label-65");
        item.setStatus(LeaseSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseSlotStatus.REQUESTED), "move");
    }
}

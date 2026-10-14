package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSlotTest {
    @Test
    void startsInRequested() {
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("code-909", "label-140");
        assertEquals(ReceiptSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("code-909", "label-140");
        try {
            item.moveTo(ReceiptSlotStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptSlotStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("code-909", "label-140");
        item.setStatus(ReceiptSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptSlotStatus.REQUESTED), "move");
    }
}

package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendSlotTest {
    @Test
    void startsInPlanned() {
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        assertEquals(PrimaryVendorSpendSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        try {
            item.moveTo(PrimaryVendorSpendSlotStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVendorSpendSlotStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        item.setStatus(PrimaryVendorSpendSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVendorSpendSlotStatus.PLANNED), "move");
    }
}

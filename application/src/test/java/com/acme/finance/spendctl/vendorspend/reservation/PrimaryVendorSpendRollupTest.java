package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupTest {
    @Test
    void startsInRequested() {
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        assertEquals(PrimaryVendorSpendRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        try {
            item.moveTo(PrimaryVendorSpendRollupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVendorSpendRollupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        item.setStatus(PrimaryVendorSpendRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVendorSpendRollupStatus.REQUESTED), "move");
    }
}

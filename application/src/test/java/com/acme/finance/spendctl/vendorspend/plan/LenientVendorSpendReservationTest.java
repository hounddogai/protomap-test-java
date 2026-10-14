package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationTest {
    @Test
    void startsInProposed() {
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("code-908", "label-539");
        assertEquals(LenientVendorSpendReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("code-908", "label-539");
        try {
            item.moveTo(LenientVendorSpendReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientVendorSpendReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("code-908", "label-539");
        item.setStatus(LenientVendorSpendReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientVendorSpendReservationStatus.PROPOSED), "move");
    }
}

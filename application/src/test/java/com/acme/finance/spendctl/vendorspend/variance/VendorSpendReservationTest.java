package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendReservationTest {
    @Test
    void startsInNew() {
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        assertEquals(VendorSpendReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        try {
            item.moveTo(VendorSpendReservationStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendReservationStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        item.setStatus(VendorSpendReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendReservationStatus.NEW), "move");
    }
}

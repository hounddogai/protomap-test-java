package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationTest {
    @Test
    void startsInCreated() {
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("code-428", "title-463");
        assertEquals(GlobalCapitalCallReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("code-428", "title-463");
        try {
            item.moveTo(GlobalCapitalCallReservationStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCapitalCallReservationStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("code-428", "title-463");
        item.setStatus(GlobalCapitalCallReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCapitalCallReservationStatus.CREATED), "move");
    }
}

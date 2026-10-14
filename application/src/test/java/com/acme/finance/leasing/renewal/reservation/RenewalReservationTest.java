package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalReservationTest {
    @Test
    void startsInDraft() {
        RenewalReservation item = RenewalReservations.newRenewalReservation("code-85", "name-834");
        assertEquals(RenewalReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RenewalReservation item = RenewalReservations.newRenewalReservation("code-85", "name-834");
        try {
            item.moveTo(RenewalReservationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalReservationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RenewalReservation item = RenewalReservations.newRenewalReservation("code-85", "name-834");
        item.setStatus(RenewalReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalReservationStatus.DRAFT), "move");
    }
}

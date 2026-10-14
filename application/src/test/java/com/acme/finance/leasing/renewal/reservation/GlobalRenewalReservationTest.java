package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRenewalReservationTest {
    @Test
    void startsInNew() {
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        assertEquals(GlobalRenewalReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        try {
            item.moveTo(GlobalRenewalReservationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalRenewalReservationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        item.setStatus(GlobalRenewalReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalRenewalReservationStatus.NEW), "move");
    }
}

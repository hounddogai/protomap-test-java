package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralReservationTest {
    @Test
    void startsInProposed() {
        DeferralReservation item = DeferralReservations.newDeferralReservation("code-660", "title-222");
        assertEquals(DeferralReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DeferralReservation item = DeferralReservations.newDeferralReservation("code-660", "title-222");
        try {
            item.moveTo(DeferralReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DeferralReservation item = DeferralReservations.newDeferralReservation("code-660", "title-222");
        item.setStatus(DeferralReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralReservationStatus.PROPOSED), "move");
    }
}

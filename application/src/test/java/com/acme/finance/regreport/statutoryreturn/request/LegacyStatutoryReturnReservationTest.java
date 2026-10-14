package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationTest {
    @Test
    void startsInRequested() {
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        assertEquals(LegacyStatutoryReturnReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        try {
            item.moveTo(LegacyStatutoryReturnReservationStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyStatutoryReturnReservationStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        item.setStatus(LegacyStatutoryReturnReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyStatutoryReturnReservationStatus.REQUESTED), "move");
    }
}

package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationTest {
    @Test
    void startsInRequested() {
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        assertEquals(SeasonalCapitalCallReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        try {
            item.moveTo(SeasonalCapitalCallReservationStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCapitalCallReservationStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        item.setStatus(SeasonalCapitalCallReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCapitalCallReservationStatus.REQUESTED), "move");
    }
}

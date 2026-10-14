package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalForecastReservationTest {
    @Test
    void startsInDraft() {
        GlobalForecastReservation item = GlobalForecastReservations.newGlobalForecastReservation("code-327", "name-576");
        assertEquals(GlobalForecastReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        GlobalForecastReservation item = GlobalForecastReservations.newGlobalForecastReservation("code-327", "name-576");
        try {
            item.moveTo(GlobalForecastReservationStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalForecastReservationStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalForecastReservation item = GlobalForecastReservations.newGlobalForecastReservation("code-327", "name-576");
        item.setStatus(GlobalForecastReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalForecastReservationStatus.DRAFT), "move");
    }
}

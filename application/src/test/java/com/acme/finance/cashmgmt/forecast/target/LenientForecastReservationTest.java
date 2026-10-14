package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientForecastReservationTest {
    @Test
    void startsInCreated() {
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("code-979", "label-642");
        assertEquals(LenientForecastReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("code-979", "label-642");
        try {
            item.moveTo(LenientForecastReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientForecastReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("code-979", "label-642");
        item.setStatus(LenientForecastReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientForecastReservationStatus.CREATED), "move");
    }
}

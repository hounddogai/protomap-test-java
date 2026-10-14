package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastReservationTest {
    @Test
    void startsInCreated() {
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        assertEquals(WeightedForecastReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        try {
            item.moveTo(WeightedForecastReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedForecastReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        item.setStatus(WeightedForecastReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedForecastReservationStatus.CREATED), "move");
    }
}

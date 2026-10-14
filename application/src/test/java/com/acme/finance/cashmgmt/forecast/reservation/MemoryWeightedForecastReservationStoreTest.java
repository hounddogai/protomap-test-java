package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedForecastReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedForecastReservationStore store = WeightedForecastReservationStores.newMemoryWeightedForecastReservationStore();
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        store.save(item);
        WeightedForecastReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientForecastReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientForecastReservationStore store = LenientForecastReservationStores.newMemoryLenientForecastReservationStore();
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("code-979", "label-642");
        store.save(item);
        LenientForecastReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

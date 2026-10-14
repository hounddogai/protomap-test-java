package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalForecastReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalForecastReservationStore store = GlobalForecastReservationStores.newMemoryGlobalForecastReservationStore();
        GlobalForecastReservation item = GlobalForecastReservations.newGlobalForecastReservation("code-327", "name-576");
        store.save(item);
        GlobalForecastReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

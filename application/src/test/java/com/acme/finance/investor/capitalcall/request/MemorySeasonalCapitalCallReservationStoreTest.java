package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCapitalCallReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCapitalCallReservationStore store = SeasonalCapitalCallReservationStores.newMemorySeasonalCapitalCallReservationStore();
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        store.save(item);
        SeasonalCapitalCallReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

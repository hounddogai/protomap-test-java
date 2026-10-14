package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedFundReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedFundReservationStore store = WeightedFundReservationStores.newMemoryWeightedFundReservationStore();
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        store.save(item);
        WeightedFundReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

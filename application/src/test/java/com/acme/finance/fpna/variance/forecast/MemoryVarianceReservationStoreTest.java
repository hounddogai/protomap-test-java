package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceReservationStore store = VarianceReservationStores.newMemoryVarianceReservationStore();
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        store.save(item);
        VarianceReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

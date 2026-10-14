package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolReservationStore store = PoolReservationStores.newMemoryPoolReservationStore();
        PoolReservation item = PoolReservations.newPoolReservation("code-752", "name-937");
        store.save(item);
        PoolReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

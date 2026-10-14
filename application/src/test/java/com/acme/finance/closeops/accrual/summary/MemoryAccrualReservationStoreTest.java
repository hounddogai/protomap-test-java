package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualReservationStore store = AccrualReservationStores.newMemoryAccrualReservationStore();
        AccrualReservation item = AccrualReservations.newAccrualReservation("code-390", "name-834");
        store.save(item);
        AccrualReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

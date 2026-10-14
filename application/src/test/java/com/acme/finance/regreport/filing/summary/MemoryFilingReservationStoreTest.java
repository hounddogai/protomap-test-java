package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingReservationStore store = FilingReservationStores.newMemoryFilingReservationStore();
        FilingReservation item = FilingReservations.newFilingReservation("code-137", "title-860");
        store.save(item);
        FilingReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

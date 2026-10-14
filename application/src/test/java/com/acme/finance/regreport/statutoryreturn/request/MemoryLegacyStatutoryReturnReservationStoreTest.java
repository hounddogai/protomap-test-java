package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyStatutoryReturnReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyStatutoryReturnReservationStore store = LegacyStatutoryReturnReservationStores.newMemoryLegacyStatutoryReturnReservationStore();
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        store.save(item);
        LegacyStatutoryReturnReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

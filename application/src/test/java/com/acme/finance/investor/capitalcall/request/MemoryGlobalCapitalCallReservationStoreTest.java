package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCapitalCallReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCapitalCallReservationStore store = GlobalCapitalCallReservationStores.newMemoryGlobalCapitalCallReservationStore();
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("code-428", "title-463");
        store.save(item);
        GlobalCapitalCallReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

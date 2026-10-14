package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalRenewalReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalRenewalReservationStore store = GlobalRenewalReservationStores.newMemoryGlobalRenewalReservationStore();
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        store.save(item);
        GlobalRenewalReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

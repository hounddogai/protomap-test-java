package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalReservationStore store = RenewalReservationStores.newMemoryRenewalReservationStore();
        RenewalReservation item = RenewalReservations.newRenewalReservation("code-85", "name-834");
        store.save(item);
        RenewalReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

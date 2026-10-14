package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionReservationStore store = SubmissionReservationStores.newMemorySubmissionReservationStore();
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("code-114", "name-594");
        store.save(item);
        SubmissionReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

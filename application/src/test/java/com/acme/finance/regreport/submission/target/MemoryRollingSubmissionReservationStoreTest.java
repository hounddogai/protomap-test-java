package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingSubmissionReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingSubmissionReservationStore store = RollingSubmissionReservationStores.newMemoryRollingSubmissionReservationStore();
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        store.save(item);
        RollingSubmissionReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

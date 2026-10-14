package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalReservationStore store = JournalReservationStores.newMemoryJournalReservationStore();
        JournalReservation item = JournalReservations.newJournalReservation("code-396", "title-899");
        store.save(item);
        JournalReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

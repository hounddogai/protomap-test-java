package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledConsolidationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledConsolidationReservationStore store = ScheduledConsolidationReservationStores.newMemoryScheduledConsolidationReservationStore();
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        store.save(item);
        ScheduledConsolidationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

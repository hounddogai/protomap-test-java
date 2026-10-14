package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationReservationStore store = ConsolidationReservationStores.newMemoryConsolidationReservationStore();
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("code-763", "label-454");
        store.save(item);
        ConsolidationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

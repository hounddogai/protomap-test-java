package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusReservationStore store = NexusReservationStores.newMemoryNexusReservationStore();
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        store.save(item);
        NexusReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

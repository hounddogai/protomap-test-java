package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveReconciliationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveReconciliationReservationStore store = AdaptiveReconciliationReservationStores.newMemoryAdaptiveReconciliationReservationStore();
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        store.save(item);
        AdaptiveReconciliationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

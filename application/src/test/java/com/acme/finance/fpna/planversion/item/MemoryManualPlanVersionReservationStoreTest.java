package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPlanVersionReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPlanVersionReservationStore store = ManualPlanVersionReservationStores.newMemoryManualPlanVersionReservationStore();
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("code-542", "title-735");
        store.save(item);
        ManualPlanVersionReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

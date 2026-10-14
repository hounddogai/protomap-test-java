package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionReservationStore store = PlanVersionReservationStores.newMemoryPlanVersionReservationStore();
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("code-503", "title-175");
        store.save(item);
        PlanVersionReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanReservationStore store = HeadcountPlanReservationStores.newMemoryHeadcountPlanReservationStore();
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("code-971", "label-720");
        store.save(item);
        HeadcountPlanReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

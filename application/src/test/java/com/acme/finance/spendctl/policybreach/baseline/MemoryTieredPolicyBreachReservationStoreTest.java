package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPolicyBreachReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPolicyBreachReservationStore store = TieredPolicyBreachReservationStores.newMemoryTieredPolicyBreachReservationStore();
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        store.save(item);
        TieredPolicyBreachReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachReservationStore store = PolicyBreachReservationStores.newMemoryPolicyBreachReservationStore();
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("code-315", "label-41");
        store.save(item);
        PolicyBreachReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

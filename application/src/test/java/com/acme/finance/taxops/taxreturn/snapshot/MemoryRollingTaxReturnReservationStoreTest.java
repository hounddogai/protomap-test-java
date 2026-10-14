package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingTaxReturnReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingTaxReturnReservationStore store = RollingTaxReturnReservationStores.newMemoryRollingTaxReturnReservationStore();
        RollingTaxReturnReservation item = RollingTaxReturnReservations.newRollingTaxReturnReservation("code-647", "name-566");
        store.save(item);
        RollingTaxReturnReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

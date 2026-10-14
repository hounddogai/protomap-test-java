package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedAmortizationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedAmortizationReservationStore store = CappedAmortizationReservationStores.newMemoryCappedAmortizationReservationStore();
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        store.save(item);
        CappedAmortizationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

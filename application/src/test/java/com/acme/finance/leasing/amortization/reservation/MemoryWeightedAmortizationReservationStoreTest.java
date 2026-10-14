package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAmortizationReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAmortizationReservationStore store = WeightedAmortizationReservationStores.newMemoryWeightedAmortizationReservationStore();
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        store.save(item);
        WeightedAmortizationReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

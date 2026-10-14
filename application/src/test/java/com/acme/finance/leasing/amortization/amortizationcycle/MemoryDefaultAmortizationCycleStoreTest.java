package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultAmortizationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultAmortizationCycleStore store = DefaultAmortizationCycleStores.newMemoryDefaultAmortizationCycleStore();
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        store.save(item);
        DefaultAmortizationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

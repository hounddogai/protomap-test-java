package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationCycleStore store = AmortizationCycleStores.newMemoryAmortizationCycleStore();
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        store.save(item);
        AmortizationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

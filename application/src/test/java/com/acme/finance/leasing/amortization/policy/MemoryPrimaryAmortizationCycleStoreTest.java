package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAmortizationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAmortizationCycleStore store = PrimaryAmortizationCycleStores.newMemoryPrimaryAmortizationCycleStore();
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        store.save(item);
        PrimaryAmortizationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

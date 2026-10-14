package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAmortizationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAmortizationSnapshotStore store = WeightedAmortizationSnapshotStores.newMemoryWeightedAmortizationSnapshotStore();
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        store.save(item);
        WeightedAmortizationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

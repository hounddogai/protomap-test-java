package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAccrualSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAccrualSnapshotStore store = WeightedAccrualSnapshotStores.newMemoryWeightedAccrualSnapshotStore();
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        store.save(item);
        WeightedAccrualSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

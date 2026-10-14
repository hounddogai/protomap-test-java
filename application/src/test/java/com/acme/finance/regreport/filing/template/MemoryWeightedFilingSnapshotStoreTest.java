package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedFilingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedFilingSnapshotStore store = WeightedFilingSnapshotStores.newMemoryWeightedFilingSnapshotStore();
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("code-902", "title-727");
        store.save(item);
        WeightedFilingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

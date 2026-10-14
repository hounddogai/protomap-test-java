package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedBankStatementSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedBankStatementSnapshotStore store = WeightedBankStatementSnapshotStores.newMemoryWeightedBankStatementSnapshotStore();
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("code-634", "label-377");
        store.save(item);
        WeightedBankStatementSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

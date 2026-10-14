package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedApprovalChainSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedApprovalChainSnapshotStore store = WeightedApprovalChainSnapshotStores.newMemoryWeightedApprovalChainSnapshotStore();
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("code-4", "name-409");
        store.save(item);
        WeightedApprovalChainSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

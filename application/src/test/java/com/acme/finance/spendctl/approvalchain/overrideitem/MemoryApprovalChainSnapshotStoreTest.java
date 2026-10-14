package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainSnapshotStore store = ApprovalChainSnapshotStores.newMemoryApprovalChainSnapshotStore();
        ApprovalChainSnapshot item = ApprovalChainSnapshots.newApprovalChainSnapshot("code-61", "label-777");
        store.save(item);
        ApprovalChainSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

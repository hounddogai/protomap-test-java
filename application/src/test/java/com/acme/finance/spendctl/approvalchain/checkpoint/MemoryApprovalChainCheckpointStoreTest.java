package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainCheckpointStore store = ApprovalChainCheckpointStores.newMemoryApprovalChainCheckpointStore();
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("code-791", "name-166");
        store.save(item);
        ApprovalChainCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

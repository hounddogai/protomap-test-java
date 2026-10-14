package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedApprovalChainCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedApprovalChainCycleStore store = BatchedApprovalChainCycleStores.newMemoryBatchedApprovalChainCycleStore();
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("code-305", "name-999");
        store.save(item);
        BatchedApprovalChainCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

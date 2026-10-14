package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainCycleStore store = ApprovalChainCycleStores.newMemoryApprovalChainCycleStore();
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("code-23", "label-973");
        store.save(item);
        ApprovalChainCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainEstimateStore store = ApprovalChainEstimateStores.newMemoryApprovalChainEstimateStore();
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("code-475", "title-573");
        store.save(item);
        ApprovalChainEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

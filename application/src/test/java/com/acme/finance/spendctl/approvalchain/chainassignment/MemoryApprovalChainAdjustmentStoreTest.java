package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainAdjustmentStore store = ApprovalChainAdjustmentStores.newMemoryApprovalChainAdjustmentStore();
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        store.save(item);
        ApprovalChainAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

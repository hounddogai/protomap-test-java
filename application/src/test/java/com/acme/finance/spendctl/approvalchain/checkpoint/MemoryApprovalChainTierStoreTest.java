package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainTierStore store = ApprovalChainTierStores.newMemoryApprovalChainTierStore();
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        store.save(item);
        ApprovalChainTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

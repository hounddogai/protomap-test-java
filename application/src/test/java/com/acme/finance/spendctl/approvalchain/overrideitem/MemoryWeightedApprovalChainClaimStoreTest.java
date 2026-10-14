package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedApprovalChainClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedApprovalChainClaimStore store = WeightedApprovalChainClaimStores.newMemoryWeightedApprovalChainClaimStore();
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        store.save(item);
        WeightedApprovalChainClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

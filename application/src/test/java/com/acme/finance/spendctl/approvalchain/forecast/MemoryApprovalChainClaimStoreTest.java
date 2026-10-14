package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainClaimStore store = ApprovalChainClaimStores.newMemoryApprovalChainClaimStore();
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("code-790", "label-181");
        store.save(item);
        ApprovalChainClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

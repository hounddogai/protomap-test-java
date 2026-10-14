package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualApprovalChainClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualApprovalChainClaimStore store = ManualApprovalChainClaimStores.newMemoryManualApprovalChainClaimStore();
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        store.save(item);
        ManualApprovalChainClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

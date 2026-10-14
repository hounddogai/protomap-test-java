package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainOverrideStore store = ApprovalChainOverrideStores.newMemoryApprovalChainOverrideStore();
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("code-859", "name-422");
        store.save(item);
        ApprovalChainOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

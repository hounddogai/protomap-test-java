package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainRequestStore store = ApprovalChainRequestStores.newMemoryApprovalChainRequestStore();
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("code-979", "title-920");
        store.save(item);
        ApprovalChainRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

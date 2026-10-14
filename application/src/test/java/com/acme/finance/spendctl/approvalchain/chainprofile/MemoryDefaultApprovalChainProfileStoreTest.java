package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultApprovalChainProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultApprovalChainProfileStore store = DefaultApprovalChainProfileStores.newMemoryDefaultApprovalChainProfileStore();
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("code-79", "label-759");
        store.save(item);
        DefaultApprovalChainProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

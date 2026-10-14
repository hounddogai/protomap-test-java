package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainAllocationStore store = ApprovalChainAllocationStores.newMemoryApprovalChainAllocationStore();
        ApprovalChainAllocation item = ApprovalChainAllocations.newApprovalChainAllocation("code-106", "title-884");
        store.save(item);
        ApprovalChainAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalApprovalChainAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalApprovalChainAllocationStore store = GlobalApprovalChainAllocationStores.newMemoryGlobalApprovalChainAllocationStore();
        GlobalApprovalChainAllocation item = GlobalApprovalChainAllocations.newGlobalApprovalChainAllocation("code-149", "title-248");
        store.save(item);
        GlobalApprovalChainAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

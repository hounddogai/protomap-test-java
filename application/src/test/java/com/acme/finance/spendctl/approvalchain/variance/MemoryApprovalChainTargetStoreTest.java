package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainTargetStore store = ApprovalChainTargetStores.newMemoryApprovalChainTargetStore();
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("code-155", "name-929");
        store.save(item);
        ApprovalChainTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

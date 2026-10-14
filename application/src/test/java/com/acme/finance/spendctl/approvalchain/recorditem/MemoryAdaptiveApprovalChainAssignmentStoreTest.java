package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveApprovalChainAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveApprovalChainAssignmentStore store = AdaptiveApprovalChainAssignmentStores.newMemoryAdaptiveApprovalChainAssignmentStore();
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("code-130", "name-42");
        store.save(item);
        AdaptiveApprovalChainAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

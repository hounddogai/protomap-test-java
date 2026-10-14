package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryApprovalChainAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryApprovalChainAssignmentStore store = PrimaryApprovalChainAssignmentStores.newMemoryPrimaryApprovalChainAssignmentStore();
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        store.save(item);
        PrimaryApprovalChainAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

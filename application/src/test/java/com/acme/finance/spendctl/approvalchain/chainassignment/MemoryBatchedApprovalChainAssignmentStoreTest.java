package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedApprovalChainAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedApprovalChainAssignmentStore store = BatchedApprovalChainAssignmentStores.newMemoryBatchedApprovalChainAssignmentStore();
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        store.save(item);
        BatchedApprovalChainAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

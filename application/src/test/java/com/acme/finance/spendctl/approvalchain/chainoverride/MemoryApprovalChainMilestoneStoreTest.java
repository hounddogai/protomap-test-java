package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainMilestoneStore store = ApprovalChainMilestoneStores.newMemoryApprovalChainMilestoneStore();
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        store.save(item);
        ApprovalChainMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

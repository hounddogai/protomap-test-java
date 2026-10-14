package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainPlanStore store = ApprovalChainPlanStores.newMemoryApprovalChainPlanStore();
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        store.save(item);
        ApprovalChainPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

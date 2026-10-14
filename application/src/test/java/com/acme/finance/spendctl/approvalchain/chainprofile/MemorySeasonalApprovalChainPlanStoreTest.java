package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalApprovalChainPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalApprovalChainPlanStore store = SeasonalApprovalChainPlanStores.newMemorySeasonalApprovalChainPlanStore();
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("code-150", "name-983");
        store.save(item);
        SeasonalApprovalChainPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

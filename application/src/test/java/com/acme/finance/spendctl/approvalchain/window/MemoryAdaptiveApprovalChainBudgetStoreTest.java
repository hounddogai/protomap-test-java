package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveApprovalChainBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveApprovalChainBudgetStore store = AdaptiveApprovalChainBudgetStores.newMemoryAdaptiveApprovalChainBudgetStore();
        AdaptiveApprovalChainBudget item = AdaptiveApprovalChainBudgets.newAdaptiveApprovalChainBudget("code-602", "title-645");
        store.save(item);
        AdaptiveApprovalChainBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

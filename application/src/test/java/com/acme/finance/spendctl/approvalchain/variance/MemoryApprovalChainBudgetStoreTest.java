package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainBudgetStore store = ApprovalChainBudgetStores.newMemoryApprovalChainBudgetStore();
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        store.save(item);
        ApprovalChainBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

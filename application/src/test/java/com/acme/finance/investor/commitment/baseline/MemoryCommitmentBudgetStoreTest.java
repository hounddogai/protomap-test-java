package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentBudgetStore store = CommitmentBudgetStores.newMemoryCommitmentBudgetStore();
        CommitmentBudget item = CommitmentBudgets.newCommitmentBudget("code-854", "title-128");
        store.save(item);
        CommitmentBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

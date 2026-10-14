package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredSubmissionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredSubmissionBudgetStore store = TieredSubmissionBudgetStores.newMemoryTieredSubmissionBudgetStore();
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("code-686", "name-513");
        store.save(item);
        TieredSubmissionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

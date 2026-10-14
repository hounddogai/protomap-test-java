package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingSubmissionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingSubmissionBudgetStore store = PendingSubmissionBudgetStores.newMemoryPendingSubmissionBudgetStore();
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("code-154", "label-749");
        store.save(item);
        PendingSubmissionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

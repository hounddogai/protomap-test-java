package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionTierStore store = SubmissionTierStores.newMemorySubmissionTierStore();
        SubmissionTier item = SubmissionTiers.newSubmissionTier("code-231", "title-583");
        store.save(item);
        SubmissionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

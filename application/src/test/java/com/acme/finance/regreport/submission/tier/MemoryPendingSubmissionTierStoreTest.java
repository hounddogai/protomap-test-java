package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingSubmissionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingSubmissionTierStore store = PendingSubmissionTierStores.newMemoryPendingSubmissionTierStore();
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        store.save(item);
        PendingSubmissionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

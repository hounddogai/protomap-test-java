package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionRollupStore store = SubmissionRollupStores.newMemorySubmissionRollupStore();
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        store.save(item);
        SubmissionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

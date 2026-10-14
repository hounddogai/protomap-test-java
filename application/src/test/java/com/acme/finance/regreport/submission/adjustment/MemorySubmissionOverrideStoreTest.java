package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionOverrideStore store = SubmissionOverrideStores.newMemorySubmissionOverrideStore();
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("code-509", "label-652");
        store.save(item);
        SubmissionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

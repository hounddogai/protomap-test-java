package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionProfileStore store = SubmissionProfileStores.newMemorySubmissionProfileStore();
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        store.save(item);
        SubmissionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

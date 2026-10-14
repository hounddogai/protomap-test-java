package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionGroupStore store = SubmissionGroupStores.newMemorySubmissionGroupStore();
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        store.save(item);
        SubmissionGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

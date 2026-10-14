package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionRequestStore store = SubmissionRequestStores.newMemorySubmissionRequestStore();
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        store.save(item);
        SubmissionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

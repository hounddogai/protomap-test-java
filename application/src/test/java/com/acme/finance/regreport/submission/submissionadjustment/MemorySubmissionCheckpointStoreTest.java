package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionCheckpointStore store = SubmissionCheckpointStores.newMemorySubmissionCheckpointStore();
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        store.save(item);
        SubmissionCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

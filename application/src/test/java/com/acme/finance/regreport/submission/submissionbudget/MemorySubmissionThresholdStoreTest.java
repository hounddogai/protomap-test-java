package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionThresholdStore store = SubmissionThresholdStores.newMemorySubmissionThresholdStore();
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        store.save(item);
        SubmissionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

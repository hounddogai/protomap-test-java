package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionTargetStore store = SubmissionTargetStores.newMemorySubmissionTargetStore();
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("code-3", "label-370");
        store.save(item);
        SubmissionTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionSegmentStore store = SubmissionSegmentStores.newMemorySubmissionSegmentStore();
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("code-685", "name-391");
        store.save(item);
        SubmissionSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

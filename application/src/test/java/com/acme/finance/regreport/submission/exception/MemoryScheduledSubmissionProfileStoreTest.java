package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledSubmissionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledSubmissionProfileStore store = ScheduledSubmissionProfileStores.newMemoryScheduledSubmissionProfileStore();
        ScheduledSubmissionProfile item = ScheduledSubmissionProfiles.newScheduledSubmissionProfile("code-394", "label-69");
        store.save(item);
        ScheduledSubmissionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

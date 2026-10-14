package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionScheduleStore store = SubmissionScheduleStores.newMemorySubmissionScheduleStore();
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        store.save(item);
        SubmissionSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

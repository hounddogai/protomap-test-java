package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionAssignmentStore store = SubmissionAssignmentStores.newMemorySubmissionAssignmentStore();
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("code-852", "name-114");
        store.save(item);
        SubmissionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

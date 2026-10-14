package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictSubmissionAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictSubmissionAdjustmentStore store = StrictSubmissionAdjustmentStores.newMemoryStrictSubmissionAdjustmentStore();
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("code-628", "label-519");
        store.save(item);
        StrictSubmissionAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

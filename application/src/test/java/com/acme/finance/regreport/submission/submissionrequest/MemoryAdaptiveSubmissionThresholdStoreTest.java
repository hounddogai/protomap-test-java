package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveSubmissionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveSubmissionThresholdStore store = AdaptiveSubmissionThresholdStores.newMemoryAdaptiveSubmissionThresholdStore();
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("code-424", "name-123");
        store.save(item);
        AdaptiveSubmissionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

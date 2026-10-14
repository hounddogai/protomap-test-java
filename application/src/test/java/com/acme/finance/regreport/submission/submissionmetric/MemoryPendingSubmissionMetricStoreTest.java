package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingSubmissionMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingSubmissionMetricStore store = PendingSubmissionMetricStores.newMemoryPendingSubmissionMetricStore();
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("code-988", "label-86");
        store.save(item);
        PendingSubmissionMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

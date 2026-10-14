package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionMetricStore store = SubmissionMetricStores.newMemorySubmissionMetricStore();
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("code-616", "label-330");
        store.save(item);
        SubmissionMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

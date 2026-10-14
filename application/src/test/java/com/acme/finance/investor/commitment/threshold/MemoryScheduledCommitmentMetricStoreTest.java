package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledCommitmentMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledCommitmentMetricStore store = ScheduledCommitmentMetricStores.newMemoryScheduledCommitmentMetricStore();
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("code-136", "title-253");
        store.save(item);
        ScheduledCommitmentMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

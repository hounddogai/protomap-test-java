package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAttestationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAttestationMetricStore store = BatchedAttestationMetricStores.newMemoryBatchedAttestationMetricStore();
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("code-131", "label-225");
        store.save(item);
        BatchedAttestationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCommitmentThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCommitmentThresholdStore store = DefaultCommitmentThresholdStores.newMemoryDefaultCommitmentThresholdStore();
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        store.save(item);
        DefaultCommitmentThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

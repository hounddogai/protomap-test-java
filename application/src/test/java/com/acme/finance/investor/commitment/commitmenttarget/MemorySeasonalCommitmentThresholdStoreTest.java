package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCommitmentThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCommitmentThresholdStore store = SeasonalCommitmentThresholdStores.newMemorySeasonalCommitmentThresholdStore();
        SeasonalCommitmentThreshold item = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold("code-246", "title-358");
        store.save(item);
        SeasonalCommitmentThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

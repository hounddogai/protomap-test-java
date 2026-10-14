package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCommitmentProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCommitmentProfileStore store = WeightedCommitmentProfileStores.newMemoryWeightedCommitmentProfileStore();
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        store.save(item);
        WeightedCommitmentProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

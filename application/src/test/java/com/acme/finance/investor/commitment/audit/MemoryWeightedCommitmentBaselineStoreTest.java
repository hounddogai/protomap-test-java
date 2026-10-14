package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCommitmentBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCommitmentBaselineStore store = WeightedCommitmentBaselineStores.newMemoryWeightedCommitmentBaselineStore();
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("code-412", "name-37");
        store.save(item);
        WeightedCommitmentBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

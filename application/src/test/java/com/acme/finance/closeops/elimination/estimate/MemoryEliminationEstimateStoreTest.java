package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationEstimateStore store = EliminationEstimateStores.newMemoryEliminationEstimateStore();
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("code-183", "name-547");
        store.save(item);
        EliminationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

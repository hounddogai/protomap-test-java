package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredNexusEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredNexusEstimateStore store = TieredNexusEstimateStores.newMemoryTieredNexusEstimateStore();
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        store.save(item);
        TieredNexusEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

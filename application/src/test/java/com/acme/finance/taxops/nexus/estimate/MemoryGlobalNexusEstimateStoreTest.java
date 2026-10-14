package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalNexusEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalNexusEstimateStore store = GlobalNexusEstimateStores.newMemoryGlobalNexusEstimateStore();
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("code-694", "title-93");
        store.save(item);
        GlobalNexusEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

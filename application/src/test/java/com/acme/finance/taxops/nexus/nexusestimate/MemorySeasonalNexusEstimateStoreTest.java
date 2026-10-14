package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalNexusEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalNexusEstimateStore store = SeasonalNexusEstimateStores.newMemorySeasonalNexusEstimateStore();
        SeasonalNexusEstimate item = SeasonalNexusEstimates.newSeasonalNexusEstimate("code-60", "label-123");
        store.save(item);
        SeasonalNexusEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

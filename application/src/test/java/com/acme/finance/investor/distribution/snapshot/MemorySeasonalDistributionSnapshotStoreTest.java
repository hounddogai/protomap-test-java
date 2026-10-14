package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalDistributionSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalDistributionSnapshotStore store = SeasonalDistributionSnapshotStores.newMemorySeasonalDistributionSnapshotStore();
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        store.save(item);
        SeasonalDistributionSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

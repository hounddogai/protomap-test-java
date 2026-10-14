package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalSweepThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalSweepThresholdStore store = SeasonalSweepThresholdStores.newMemorySeasonalSweepThresholdStore();
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        store.save(item);
        SeasonalSweepThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

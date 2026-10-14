package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalSweepGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalSweepGroupStore store = SeasonalSweepGroupStores.newMemorySeasonalSweepGroupStore();
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        store.save(item);
        SeasonalSweepGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredSweepCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredSweepCycleStore store = TieredSweepCycleStores.newMemoryTieredSweepCycleStore();
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        store.save(item);
        TieredSweepCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

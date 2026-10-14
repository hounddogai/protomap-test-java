package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictSweepCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictSweepCycleStore store = StrictSweepCycleStores.newMemoryStrictSweepCycleStore();
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        store.save(item);
        StrictSweepCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

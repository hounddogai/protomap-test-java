package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryEliminationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryEliminationCycleStore store = PrimaryEliminationCycleStores.newMemoryPrimaryEliminationCycleStore();
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("code-943", "label-853");
        store.save(item);
        PrimaryEliminationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

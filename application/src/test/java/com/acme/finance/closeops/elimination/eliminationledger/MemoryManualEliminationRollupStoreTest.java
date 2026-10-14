package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualEliminationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualEliminationRollupStore store = ManualEliminationRollupStores.newMemoryManualEliminationRollupStore();
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("code-748", "name-481");
        store.save(item);
        ManualEliminationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

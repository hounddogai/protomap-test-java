package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationRollupStore store = EliminationRollupStores.newMemoryEliminationRollupStore();
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        store.save(item);
        EliminationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

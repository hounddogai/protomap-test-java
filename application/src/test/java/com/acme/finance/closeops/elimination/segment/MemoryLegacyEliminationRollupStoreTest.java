package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyEliminationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyEliminationRollupStore store = LegacyEliminationRollupStores.newMemoryLegacyEliminationRollupStore();
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        store.save(item);
        LegacyEliminationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

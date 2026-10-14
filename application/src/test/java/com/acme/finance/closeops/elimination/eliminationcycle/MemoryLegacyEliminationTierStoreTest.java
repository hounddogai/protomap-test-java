package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyEliminationTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyEliminationTierStore store = LegacyEliminationTierStores.newMemoryLegacyEliminationTierStore();
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        store.save(item);
        LegacyEliminationTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

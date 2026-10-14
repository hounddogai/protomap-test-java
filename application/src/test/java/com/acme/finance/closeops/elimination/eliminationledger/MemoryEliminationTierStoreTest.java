package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationTierStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationTierStore store = EliminationTierStores.newMemoryEliminationTierStore();
        EliminationTier item = EliminationTiers.newEliminationTier("code-507", "name-713");
        store.save(item);
        EliminationTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

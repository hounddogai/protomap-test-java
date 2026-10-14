package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultEliminationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultEliminationVarianceStore store = DefaultEliminationVarianceStores.newMemoryDefaultEliminationVarianceStore();
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("code-637", "title-520");
        store.save(item);
        DefaultEliminationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

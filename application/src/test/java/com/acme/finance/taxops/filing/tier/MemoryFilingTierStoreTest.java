package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingTierStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingTierStore store = FilingTierStores.newMemoryFilingTierStore();
        FilingTier item = FilingTiers.newFilingTier("code-435", "name-369");
        store.save(item);
        FilingTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

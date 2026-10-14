package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingTierStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingTierStore store = FilingTierStores.newMemoryFilingTierStore();
        FilingTier item = FilingTiers.newFilingTier("code-74", "name-346");
        store.save(item);
        FilingTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

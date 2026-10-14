package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultNexusAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultNexusAdjustmentStore store = DefaultNexusAdjustmentStores.newMemoryDefaultNexusAdjustmentStore();
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        store.save(item);
        DefaultNexusAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

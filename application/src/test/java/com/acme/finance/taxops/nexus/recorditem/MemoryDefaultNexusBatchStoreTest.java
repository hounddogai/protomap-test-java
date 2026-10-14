package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultNexusBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultNexusBatchStore store = DefaultNexusBatchStores.newMemoryDefaultNexusBatchStore();
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        store.save(item);
        DefaultNexusBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

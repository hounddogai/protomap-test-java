package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusBaselineStore store = NexusBaselineStores.newMemoryNexusBaselineStore();
        NexusBaseline item = NexusBaselines.newNexusBaseline("code-658", "title-901");
        store.save(item);
        NexusBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

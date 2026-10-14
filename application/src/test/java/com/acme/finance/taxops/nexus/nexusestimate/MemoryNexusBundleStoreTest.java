package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusBundleStore store = NexusBundleStores.newMemoryNexusBundleStore();
        NexusBundle item = NexusBundles.newNexusBundle("code-91", "title-330");
        store.save(item);
        NexusBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

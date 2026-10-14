package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusRequestStore store = NexusRequestStores.newMemoryNexusRequestStore();
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        store.save(item);
        NexusRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

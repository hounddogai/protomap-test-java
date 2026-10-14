package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusWindowStore store = NexusWindowStores.newMemoryNexusWindowStore();
        NexusWindow item = NexusWindows.newNexusWindow("code-395", "title-336");
        store.save(item);
        NexusWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

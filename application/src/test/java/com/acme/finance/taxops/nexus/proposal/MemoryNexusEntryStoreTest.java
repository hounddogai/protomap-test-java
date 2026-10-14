package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusEntryStore store = NexusEntryStores.newMemoryNexusEntryStore();
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        store.save(item);
        NexusEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusGroupStore store = NexusGroupStores.newMemoryNexusGroupStore();
        NexusGroup item = NexusGroups.newNexusGroup("code-461", "label-629");
        store.save(item);
        NexusGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

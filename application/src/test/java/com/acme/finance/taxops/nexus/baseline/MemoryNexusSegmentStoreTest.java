package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusSegmentStore store = NexusSegmentStores.newMemoryNexusSegmentStore();
        NexusSegment item = NexusSegments.newNexusSegment("code-340", "name-258");
        store.save(item);
        NexusSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

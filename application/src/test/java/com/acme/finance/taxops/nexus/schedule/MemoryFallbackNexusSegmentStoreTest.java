package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackNexusSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackNexusSegmentStore store = FallbackNexusSegmentStores.newMemoryFallbackNexusSegmentStore();
        FallbackNexusSegment item = FallbackNexusSegments.newFallbackNexusSegment("code-899", "name-970");
        store.save(item);
        FallbackNexusSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

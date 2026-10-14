package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAllocationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAllocationSegmentStore store = RegionalAllocationSegmentStores.newMemoryRegionalAllocationSegmentStore();
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        store.save(item);
        RegionalAllocationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

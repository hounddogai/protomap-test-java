package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationSegmentStore store = AllocationSegmentStores.newMemoryAllocationSegmentStore();
        AllocationSegment item = AllocationSegments.newAllocationSegment("code-651", "name-662");
        store.save(item);
        AllocationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRightOfUseSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRightOfUseSegmentStore store = FallbackRightOfUseSegmentStores.newMemoryFallbackRightOfUseSegmentStore();
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        store.save(item);
        FallbackRightOfUseSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

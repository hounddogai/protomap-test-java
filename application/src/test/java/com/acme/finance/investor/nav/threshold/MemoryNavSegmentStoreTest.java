package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        NavSegmentStore store = NavSegmentStores.newMemoryNavSegmentStore();
        NavSegment item = NavSegments.newNavSegment("code-657", "title-579");
        store.save(item);
        NavSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictEliminationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictEliminationSegmentStore store = StrictEliminationSegmentStores.newMemoryStrictEliminationSegmentStore();
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        store.save(item);
        StrictEliminationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

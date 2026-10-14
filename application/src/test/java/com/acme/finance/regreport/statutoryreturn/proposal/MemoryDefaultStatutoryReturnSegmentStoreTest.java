package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultStatutoryReturnSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultStatutoryReturnSegmentStore store = DefaultStatutoryReturnSegmentStores.newMemoryDefaultStatutoryReturnSegmentStore();
        DefaultStatutoryReturnSegment item = DefaultStatutoryReturnSegments.newDefaultStatutoryReturnSegment("code-829", "title-873");
        store.save(item);
        DefaultStatutoryReturnSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

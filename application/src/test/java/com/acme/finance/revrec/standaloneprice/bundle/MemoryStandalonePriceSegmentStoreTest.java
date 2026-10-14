package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceSegmentStore store = StandalonePriceSegmentStores.newMemoryStandalonePriceSegmentStore();
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("code-630", "name-444");
        store.save(item);
        StandalonePriceSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

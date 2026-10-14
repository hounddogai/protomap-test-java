package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionSegmentStore store = DistributionSegmentStores.newMemoryDistributionSegmentStore();
        DistributionSegment item = DistributionSegments.newDistributionSegment("code-195", "title-887");
        store.save(item);
        DistributionSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

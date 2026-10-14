package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCreditLineSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCreditLineSegmentStore store = WeightedCreditLineSegmentStores.newMemoryWeightedCreditLineSegmentStore();
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("code-321", "title-559");
        store.save(item);
        WeightedCreditLineSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

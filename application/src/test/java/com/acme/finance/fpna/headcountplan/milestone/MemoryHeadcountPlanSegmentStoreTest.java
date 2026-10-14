package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanSegmentStore store = HeadcountPlanSegmentStores.newMemoryHeadcountPlanSegmentStore();
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("code-702", "name-49");
        store.save(item);
        HeadcountPlanSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

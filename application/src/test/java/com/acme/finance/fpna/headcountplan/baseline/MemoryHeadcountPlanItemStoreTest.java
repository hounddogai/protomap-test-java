package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanItemStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanItemStore store = HeadcountPlanItemStores.newMemoryHeadcountPlanItemStore();
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("code-683", "title-204");
        store.save(item);
        HeadcountPlanItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

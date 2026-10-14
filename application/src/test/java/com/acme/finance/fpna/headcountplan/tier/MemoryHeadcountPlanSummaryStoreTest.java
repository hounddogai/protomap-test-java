package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanSummaryStore store = HeadcountPlanSummaryStores.newMemoryHeadcountPlanSummaryStore();
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        store.save(item);
        HeadcountPlanSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

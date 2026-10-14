package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientHeadcountPlanSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientHeadcountPlanSummaryStore store = LenientHeadcountPlanSummaryStores.newMemoryLenientHeadcountPlanSummaryStore();
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("code-59", "name-403");
        store.save(item);
        LenientHeadcountPlanSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

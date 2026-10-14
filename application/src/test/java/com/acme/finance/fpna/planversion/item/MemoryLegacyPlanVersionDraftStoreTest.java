package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPlanVersionDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPlanVersionDraftStore store = LegacyPlanVersionDraftStores.newMemoryLegacyPlanVersionDraftStore();
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("code-355", "label-850");
        store.save(item);
        LegacyPlanVersionDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

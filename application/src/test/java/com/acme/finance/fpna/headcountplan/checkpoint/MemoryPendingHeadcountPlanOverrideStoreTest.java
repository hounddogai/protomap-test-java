package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingHeadcountPlanOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingHeadcountPlanOverrideStore store = PendingHeadcountPlanOverrideStores.newMemoryPendingHeadcountPlanOverrideStore();
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("code-373", "label-309");
        store.save(item);
        PendingHeadcountPlanOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackHeadcountPlanSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackHeadcountPlanSnapshotStore store = FallbackHeadcountPlanSnapshotStores.newMemoryFallbackHeadcountPlanSnapshotStore();
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("code-243", "name-88");
        store.save(item);
        FallbackHeadcountPlanSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

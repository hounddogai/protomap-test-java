package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPlanVersionItemStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPlanVersionItemStore store = PendingPlanVersionItemStores.newMemoryPendingPlanVersionItemStore();
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        store.save(item);
        PendingPlanVersionItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

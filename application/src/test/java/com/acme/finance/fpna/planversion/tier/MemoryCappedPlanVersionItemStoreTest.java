package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPlanVersionItemStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPlanVersionItemStore store = CappedPlanVersionItemStores.newMemoryCappedPlanVersionItemStore();
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        store.save(item);
        CappedPlanVersionItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

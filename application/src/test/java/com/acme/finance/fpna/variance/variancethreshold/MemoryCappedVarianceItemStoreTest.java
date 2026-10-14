package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedVarianceItemStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedVarianceItemStore store = CappedVarianceItemStores.newMemoryCappedVarianceItemStore();
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("code-761", "name-310");
        store.save(item);
        CappedVarianceItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

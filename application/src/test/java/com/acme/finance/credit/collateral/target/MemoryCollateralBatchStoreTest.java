package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralBatchStore store = CollateralBatchStores.newMemoryCollateralBatchStore();
        CollateralBatch item = CollateralBatches.newCollateralBatch("code-386", "name-73");
        store.save(item);
        CollateralBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

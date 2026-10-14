package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCollateralBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCollateralBaselineStore store = BatchedCollateralBaselineStores.newMemoryBatchedCollateralBaselineStore();
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("code-522", "title-480");
        store.save(item);
        BatchedCollateralBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

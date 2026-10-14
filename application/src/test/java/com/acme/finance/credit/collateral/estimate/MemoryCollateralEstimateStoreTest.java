package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralEstimateStore store = CollateralEstimateStores.newMemoryCollateralEstimateStore();
        CollateralEstimate item = CollateralEstimates.newCollateralEstimate("code-543", "name-882");
        store.save(item);
        CollateralEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

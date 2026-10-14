package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralVarianceStore store = CollateralVarianceStores.newMemoryCollateralVarianceStore();
        CollateralVariance item = CollateralVariances.newCollateralVariance("code-991", "label-14");
        store.save(item);
        CollateralVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

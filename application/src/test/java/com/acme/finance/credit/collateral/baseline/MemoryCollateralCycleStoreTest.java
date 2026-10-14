package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralCycleStore store = CollateralCycleStores.newMemoryCollateralCycleStore();
        CollateralCycle item = CollateralCycles.newCollateralCycle("code-527", "name-672");
        store.save(item);
        CollateralCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

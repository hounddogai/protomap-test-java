package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralRollupStore store = CollateralRollupStores.newMemoryCollateralRollupStore();
        CollateralRollup item = CollateralRollups.newCollateralRollup("code-851", "name-974");
        store.save(item);
        CollateralRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

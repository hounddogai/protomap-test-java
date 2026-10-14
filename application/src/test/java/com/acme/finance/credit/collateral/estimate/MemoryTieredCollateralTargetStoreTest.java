package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredCollateralTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredCollateralTargetStore store = TieredCollateralTargetStores.newMemoryTieredCollateralTargetStore();
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("code-703", "label-612");
        store.save(item);
        TieredCollateralTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

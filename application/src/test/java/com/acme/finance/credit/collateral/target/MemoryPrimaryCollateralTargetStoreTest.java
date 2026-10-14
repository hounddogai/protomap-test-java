package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCollateralTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCollateralTargetStore store = PrimaryCollateralTargetStores.newMemoryPrimaryCollateralTargetStore();
        PrimaryCollateralTarget item = PrimaryCollateralTargets.newPrimaryCollateralTarget("code-175", "title-527");
        store.save(item);
        PrimaryCollateralTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

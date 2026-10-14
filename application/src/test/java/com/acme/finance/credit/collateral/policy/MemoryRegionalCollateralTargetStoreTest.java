package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCollateralTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCollateralTargetStore store = RegionalCollateralTargetStores.newMemoryRegionalCollateralTargetStore();
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("code-2", "name-753");
        store.save(item);
        RegionalCollateralTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

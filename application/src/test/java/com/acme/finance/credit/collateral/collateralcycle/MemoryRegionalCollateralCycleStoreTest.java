package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCollateralCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCollateralCycleStore store = RegionalCollateralCycleStores.newMemoryRegionalCollateralCycleStore();
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        store.save(item);
        RegionalCollateralCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

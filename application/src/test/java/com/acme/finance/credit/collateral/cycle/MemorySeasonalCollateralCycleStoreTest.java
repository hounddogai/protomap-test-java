package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCollateralCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCollateralCycleStore store = SeasonalCollateralCycleStores.newMemorySeasonalCollateralCycleStore();
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        store.save(item);
        SeasonalCollateralCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

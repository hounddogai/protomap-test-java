package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackCollateralThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackCollateralThresholdStore store = FallbackCollateralThresholdStores.newMemoryFallbackCollateralThresholdStore();
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        store.save(item);
        FallbackCollateralThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCollateralMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCollateralMetricStore store = PrimaryCollateralMetricStores.newMemoryPrimaryCollateralMetricStore();
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        store.save(item);
        PrimaryCollateralMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

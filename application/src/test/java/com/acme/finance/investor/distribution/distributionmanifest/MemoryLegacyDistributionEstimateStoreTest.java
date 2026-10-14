package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyDistributionEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyDistributionEstimateStore store = LegacyDistributionEstimateStores.newMemoryLegacyDistributionEstimateStore();
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        store.save(item);
        LegacyDistributionEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

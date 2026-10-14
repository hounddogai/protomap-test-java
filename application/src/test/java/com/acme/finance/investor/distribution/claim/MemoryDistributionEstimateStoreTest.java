package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionEstimateStore store = DistributionEstimateStores.newMemoryDistributionEstimateStore();
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("code-547", "label-222");
        store.save(item);
        DistributionEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

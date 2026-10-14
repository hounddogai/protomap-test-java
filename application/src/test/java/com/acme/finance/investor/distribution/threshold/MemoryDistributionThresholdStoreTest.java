package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionThresholdStore store = DistributionThresholdStores.newMemoryDistributionThresholdStore();
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("code-790", "title-76");
        store.save(item);
        DistributionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

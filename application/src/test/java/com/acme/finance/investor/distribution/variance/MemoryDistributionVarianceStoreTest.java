package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionVarianceStore store = DistributionVarianceStores.newMemoryDistributionVarianceStore();
        DistributionVariance item = DistributionVariances.newDistributionVariance("code-872", "name-450");
        store.save(item);
        DistributionVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

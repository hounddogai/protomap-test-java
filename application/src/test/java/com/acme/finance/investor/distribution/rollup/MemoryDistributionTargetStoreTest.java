package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionTargetStore store = DistributionTargetStores.newMemoryDistributionTargetStore();
        DistributionTarget item = DistributionTargets.newDistributionTarget("code-795", "title-303");
        store.save(item);
        DistributionTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

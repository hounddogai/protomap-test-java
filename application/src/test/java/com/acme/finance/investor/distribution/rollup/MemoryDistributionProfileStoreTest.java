package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionProfileStore store = DistributionProfileStores.newMemoryDistributionProfileStore();
        DistributionProfile item = DistributionProfiles.newDistributionProfile("code-354", "label-494");
        store.save(item);
        DistributionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

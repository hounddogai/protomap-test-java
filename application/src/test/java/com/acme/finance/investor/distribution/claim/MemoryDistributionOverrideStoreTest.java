package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionOverrideStore store = DistributionOverrideStores.newMemoryDistributionOverrideStore();
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        store.save(item);
        DistributionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

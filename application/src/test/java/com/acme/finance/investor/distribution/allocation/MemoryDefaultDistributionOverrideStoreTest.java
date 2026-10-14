package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultDistributionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultDistributionOverrideStore store = DefaultDistributionOverrideStores.newMemoryDefaultDistributionOverrideStore();
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("code-287", "label-363");
        store.save(item);
        DefaultDistributionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictDistributionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictDistributionOverrideStore store = StrictDistributionOverrideStores.newMemoryStrictDistributionOverrideStore();
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        store.save(item);
        StrictDistributionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

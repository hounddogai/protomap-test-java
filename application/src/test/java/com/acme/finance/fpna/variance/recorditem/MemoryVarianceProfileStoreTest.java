package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceProfileStore store = VarianceProfileStores.newMemoryVarianceProfileStore();
        VarianceProfile item = VarianceProfiles.newVarianceProfile("code-38", "name-967");
        store.save(item);
        VarianceProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceOverrideStore store = VarianceOverrideStores.newMemoryVarianceOverrideStore();
        VarianceOverride item = VarianceOverrides.newVarianceOverride("code-245", "title-128");
        store.save(item);
        VarianceOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

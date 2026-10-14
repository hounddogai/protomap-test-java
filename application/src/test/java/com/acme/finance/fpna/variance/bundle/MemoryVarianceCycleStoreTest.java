package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceCycleStore store = VarianceCycleStores.newMemoryVarianceCycleStore();
        VarianceCycle item = VarianceCycles.newVarianceCycle("code-825", "title-182");
        store.save(item);
        VarianceCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

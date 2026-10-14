package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPoolGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPoolGroupStore store = FallbackPoolGroupStores.newMemoryFallbackPoolGroupStore();
        FallbackPoolGroup item = FallbackPoolGroups.newFallbackPoolGroup("code-867", "label-80");
        store.save(item);
        FallbackPoolGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

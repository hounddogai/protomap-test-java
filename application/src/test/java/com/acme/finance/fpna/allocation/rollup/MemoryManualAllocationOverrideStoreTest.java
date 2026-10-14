package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualAllocationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualAllocationOverrideStore store = ManualAllocationOverrideStores.newMemoryManualAllocationOverrideStore();
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        store.save(item);
        ManualAllocationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

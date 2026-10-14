package com.acme.finance.cashmgmt.sweep.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientSweepOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientSweepOverrideStore store = LenientSweepOverrideStores.newMemoryLenientSweepOverrideStore();
        LenientSweepOverride item = LenientSweepOverrides.newLenientSweepOverride("code-980", "name-887");
        store.save(item);
        LenientSweepOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

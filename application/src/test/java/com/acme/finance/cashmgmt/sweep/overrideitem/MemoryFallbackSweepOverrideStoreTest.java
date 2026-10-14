package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackSweepOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackSweepOverrideStore store = FallbackSweepOverrideStores.newMemoryFallbackSweepOverrideStore();
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("code-487", "name-522");
        store.save(item);
        FallbackSweepOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

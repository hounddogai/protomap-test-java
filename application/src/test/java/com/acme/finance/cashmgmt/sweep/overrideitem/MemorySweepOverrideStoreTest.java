package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepOverrideStore store = SweepOverrideStores.newMemorySweepOverrideStore();
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        store.save(item);
        SweepOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPoolOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPoolOverrideStore store = StrictPoolOverrideStores.newMemoryStrictPoolOverrideStore();
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        store.save(item);
        StrictPoolOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

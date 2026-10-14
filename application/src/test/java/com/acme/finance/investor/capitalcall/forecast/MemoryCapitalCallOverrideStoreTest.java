package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallOverrideStore store = CapitalCallOverrideStores.newMemoryCapitalCallOverrideStore();
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        store.save(item);
        CapitalCallOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

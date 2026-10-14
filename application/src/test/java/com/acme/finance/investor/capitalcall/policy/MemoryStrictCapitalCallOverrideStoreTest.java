package com.acme.finance.investor.capitalcall.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictCapitalCallOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictCapitalCallOverrideStore store = StrictCapitalCallOverrideStores.newMemoryStrictCapitalCallOverrideStore();
        StrictCapitalCallOverride item = StrictCapitalCallOverrides.newStrictCapitalCallOverride("code-188", "label-101");
        store.save(item);
        StrictCapitalCallOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

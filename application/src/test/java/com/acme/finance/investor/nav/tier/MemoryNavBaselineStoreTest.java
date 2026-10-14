package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        NavBaselineStore store = NavBaselineStores.newMemoryNavBaselineStore();
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        store.save(item);
        NavBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

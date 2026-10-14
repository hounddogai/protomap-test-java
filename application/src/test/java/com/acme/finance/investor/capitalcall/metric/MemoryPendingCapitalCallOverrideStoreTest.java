package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCapitalCallOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCapitalCallOverrideStore store = PendingCapitalCallOverrideStores.newMemoryPendingCapitalCallOverrideStore();
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("code-181", "label-211");
        store.save(item);
        PendingCapitalCallOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

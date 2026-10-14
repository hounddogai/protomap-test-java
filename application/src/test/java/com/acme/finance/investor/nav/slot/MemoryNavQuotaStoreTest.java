package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        NavQuotaStore store = NavQuotaStores.newMemoryNavQuotaStore();
        NavQuota item = NavQuotas.newNavQuota("code-790", "label-12");
        store.save(item);
        NavQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

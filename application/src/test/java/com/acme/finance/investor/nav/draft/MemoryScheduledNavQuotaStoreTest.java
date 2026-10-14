package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledNavQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledNavQuotaStore store = ScheduledNavQuotaStores.newMemoryScheduledNavQuotaStore();
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        store.save(item);
        ScheduledNavQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

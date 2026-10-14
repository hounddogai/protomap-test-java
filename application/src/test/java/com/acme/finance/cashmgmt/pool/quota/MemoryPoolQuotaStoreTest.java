package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolQuotaStore store = PoolQuotaStores.newMemoryPoolQuotaStore();
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        store.save(item);
        PoolQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

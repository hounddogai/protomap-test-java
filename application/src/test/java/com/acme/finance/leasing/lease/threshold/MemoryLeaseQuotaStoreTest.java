package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseQuotaStore store = LeaseQuotaStores.newMemoryLeaseQuotaStore();
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        store.save(item);
        LeaseQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

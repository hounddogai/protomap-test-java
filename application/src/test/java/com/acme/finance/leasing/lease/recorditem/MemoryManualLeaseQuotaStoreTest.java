package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLeaseQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLeaseQuotaStore store = ManualLeaseQuotaStores.newMemoryManualLeaseQuotaStore();
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        store.save(item);
        ManualLeaseQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

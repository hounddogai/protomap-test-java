package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRightOfUseQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRightOfUseQuotaStore store = PrimaryRightOfUseQuotaStores.newMemoryPrimaryRightOfUseQuotaStore();
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        store.save(item);
        PrimaryRightOfUseQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

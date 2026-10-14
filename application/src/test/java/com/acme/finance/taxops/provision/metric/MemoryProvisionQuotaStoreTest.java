package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionQuotaStore store = ProvisionQuotaStores.newMemoryProvisionQuotaStore();
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("code-764", "label-453");
        store.save(item);
        ProvisionQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

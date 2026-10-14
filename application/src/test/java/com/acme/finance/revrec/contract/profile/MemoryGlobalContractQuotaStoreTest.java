package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalContractQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalContractQuotaStore store = GlobalContractQuotaStores.newMemoryGlobalContractQuotaStore();
        GlobalContractQuota item = GlobalContractQuotas.newGlobalContractQuota("code-448", "label-696");
        store.save(item);
        GlobalContractQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

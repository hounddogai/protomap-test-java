package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallQuotaStore store = CapitalCallQuotaStores.newMemoryCapitalCallQuotaStore();
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        store.save(item);
        CapitalCallQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachQuotaStore store = LimitBreachQuotaStores.newMemoryLimitBreachQuotaStore();
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("code-237", "title-183");
        store.save(item);
        LimitBreachQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultLimitBreachQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultLimitBreachQuotaStore store = DefaultLimitBreachQuotaStores.newMemoryDefaultLimitBreachQuotaStore();
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        store.save(item);
        DefaultLimitBreachQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationQuotaStore store = ValidationQuotaStores.newMemoryValidationQuotaStore();
        ValidationQuota item = ValidationQuotas.newValidationQuota("code-504", "name-700");
        store.save(item);
        ValidationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

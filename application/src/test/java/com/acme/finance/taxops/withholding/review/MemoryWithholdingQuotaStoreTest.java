package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingQuotaStore store = WithholdingQuotaStores.newMemoryWithholdingQuotaStore();
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        store.save(item);
        WithholdingQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

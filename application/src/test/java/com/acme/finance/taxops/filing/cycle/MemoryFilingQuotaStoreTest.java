package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingQuotaStore store = FilingQuotaStores.newMemoryFilingQuotaStore();
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        store.save(item);
        FilingQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

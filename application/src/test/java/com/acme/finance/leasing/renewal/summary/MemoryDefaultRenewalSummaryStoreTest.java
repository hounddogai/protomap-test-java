package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultRenewalSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultRenewalSummaryStore store = DefaultRenewalSummaryStores.newMemoryDefaultRenewalSummaryStore();
        DefaultRenewalSummary item = DefaultRenewalSummaries.newDefaultRenewalSummary("code-267", "title-610");
        store.save(item);
        DefaultRenewalSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

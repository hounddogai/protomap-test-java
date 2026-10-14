package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionSummaryStore store = ProvisionSummaryStores.newMemoryProvisionSummaryStore();
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        store.save(item);
        ProvisionSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

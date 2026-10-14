package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictProvisionSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictProvisionSummaryStore store = StrictProvisionSummaryStores.newMemoryStrictProvisionSummaryStore();
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("code-893", "name-246");
        store.save(item);
        StrictProvisionSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

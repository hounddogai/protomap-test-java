package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingProvisionSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingProvisionSummaryStore store = RollingProvisionSummaryStores.newMemoryRollingProvisionSummaryStore();
        RollingProvisionSummary item = RollingProvisionSummaries.newRollingProvisionSummary("code-565", "name-421");
        store.save(item);
        RollingProvisionSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

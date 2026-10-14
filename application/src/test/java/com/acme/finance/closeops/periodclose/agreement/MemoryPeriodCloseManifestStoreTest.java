package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseManifestStore store = PeriodCloseManifestStores.newMemoryPeriodCloseManifestStore();
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("code-955", "title-217");
        store.save(item);
        PeriodCloseManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

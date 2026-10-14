package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalSpendLimitManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalSpendLimitManifestStore store = RegionalSpendLimitManifestStores.newMemoryRegionalSpendLimitManifestStore();
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("code-357", "name-186");
        store.save(item);
        RegionalSpendLimitManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

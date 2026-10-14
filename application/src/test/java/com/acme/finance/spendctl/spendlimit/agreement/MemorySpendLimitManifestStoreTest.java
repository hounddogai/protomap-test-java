package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitManifestStore store = SpendLimitManifestStores.newMemorySpendLimitManifestStore();
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        store.save(item);
        SpendLimitManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

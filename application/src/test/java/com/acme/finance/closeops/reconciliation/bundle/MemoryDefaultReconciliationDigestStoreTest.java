package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultReconciliationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultReconciliationDigestStore store = DefaultReconciliationDigestStores.newMemoryDefaultReconciliationDigestStore();
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("code-679", "title-200");
        store.save(item);
        DefaultReconciliationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

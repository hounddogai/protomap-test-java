package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationDigestStore store = ReconciliationDigestStores.newMemoryReconciliationDigestStore();
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("code-456", "label-283");
        store.save(item);
        ReconciliationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

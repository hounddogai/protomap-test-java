package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationClaimStore store = ReconciliationClaimStores.newMemoryReconciliationClaimStore();
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("code-24", "label-818");
        store.save(item);
        ReconciliationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

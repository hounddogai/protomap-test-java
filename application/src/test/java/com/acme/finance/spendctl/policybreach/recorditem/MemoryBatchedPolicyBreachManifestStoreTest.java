package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPolicyBreachManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPolicyBreachManifestStore store = BatchedPolicyBreachManifestStores.newMemoryBatchedPolicyBreachManifestStore();
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("code-710", "name-182");
        store.save(item);
        BatchedPolicyBreachManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachManifestStore store = PolicyBreachManifestStores.newMemoryPolicyBreachManifestStore();
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("code-630", "label-284");
        store.save(item);
        PolicyBreachManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

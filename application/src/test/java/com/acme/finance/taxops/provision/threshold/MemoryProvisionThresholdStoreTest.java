package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionThresholdStore store = ProvisionThresholdStores.newMemoryProvisionThresholdStore();
        ProvisionThreshold item = ProvisionThresholds.newProvisionThreshold("code-430", "name-743");
        store.save(item);
        ProvisionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

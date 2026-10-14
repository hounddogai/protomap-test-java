package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictProvisionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictProvisionThresholdStore store = StrictProvisionThresholdStores.newMemoryStrictProvisionThresholdStore();
        StrictProvisionThreshold item = StrictProvisionThresholds.newStrictProvisionThreshold("code-398", "name-725");
        store.save(item);
        StrictProvisionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

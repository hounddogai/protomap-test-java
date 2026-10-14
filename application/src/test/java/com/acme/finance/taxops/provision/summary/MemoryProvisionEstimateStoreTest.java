package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionEstimateStore store = ProvisionEstimateStores.newMemoryProvisionEstimateStore();
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        store.save(item);
        ProvisionEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

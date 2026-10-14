package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualExposurePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualExposurePolicyStore store = ManualExposurePolicyStores.newMemoryManualExposurePolicyStore();
        ManualExposurePolicy item = ManualExposurePolicies.newManualExposurePolicy("code-722", "name-220");
        store.save(item);
        ManualExposurePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

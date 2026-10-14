package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRemeasurementPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRemeasurementPolicyStore store = ManualRemeasurementPolicyStores.newMemoryManualRemeasurementPolicyStore();
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        store.save(item);
        ManualRemeasurementPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

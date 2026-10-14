package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationEstimateStore store = ValidationEstimateStores.newMemoryValidationEstimateStore();
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        store.save(item);
        ValidationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

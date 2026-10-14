package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationAllocationStore store = ValidationAllocationStores.newMemoryValidationAllocationStore();
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("code-833", "label-791");
        store.save(item);
        ValidationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

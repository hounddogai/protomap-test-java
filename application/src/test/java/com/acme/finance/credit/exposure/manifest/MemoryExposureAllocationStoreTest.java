package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureAllocationStore store = ExposureAllocationStores.newMemoryExposureAllocationStore();
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        store.save(item);
        ExposureAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

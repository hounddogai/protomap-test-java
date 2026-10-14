package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredExposureAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredExposureAllocationStore store = TieredExposureAllocationStores.newMemoryTieredExposureAllocationStore();
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        store.save(item);
        TieredExposureAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

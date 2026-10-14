package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationMappingStore store = AllocationMappingStores.newMemoryAllocationMappingStore();
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        store.save(item);
        AllocationMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

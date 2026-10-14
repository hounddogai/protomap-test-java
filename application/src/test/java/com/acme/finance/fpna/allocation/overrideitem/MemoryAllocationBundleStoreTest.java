package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationBundleStore store = AllocationBundleStores.newMemoryAllocationBundleStore();
        AllocationBundle item = AllocationBundles.newAllocationBundle("code-392", "label-527");
        store.save(item);
        AllocationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

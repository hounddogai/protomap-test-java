package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientAllocationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientAllocationBundleStore store = LenientAllocationBundleStores.newMemoryLenientAllocationBundleStore();
        LenientAllocationBundle item = LenientAllocationBundles.newLenientAllocationBundle("code-215", "title-809");
        store.save(item);
        LenientAllocationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

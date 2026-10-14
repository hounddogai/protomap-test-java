package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationDigestStore store = AllocationDigestStores.newMemoryAllocationDigestStore();
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-423", "title-892");
        store.save(item);
        AllocationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

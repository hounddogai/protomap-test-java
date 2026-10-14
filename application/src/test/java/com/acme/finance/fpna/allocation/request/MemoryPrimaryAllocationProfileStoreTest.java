package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAllocationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAllocationProfileStore store = PrimaryAllocationProfileStores.newMemoryPrimaryAllocationProfileStore();
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("code-111", "title-556");
        store.save(item);
        PrimaryAllocationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

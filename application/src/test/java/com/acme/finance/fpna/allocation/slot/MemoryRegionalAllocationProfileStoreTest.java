package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAllocationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAllocationProfileStore store = RegionalAllocationProfileStores.newMemoryRegionalAllocationProfileStore();
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("code-147", "name-500");
        store.save(item);
        RegionalAllocationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

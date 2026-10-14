package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationWindowStore store = AllocationWindowStores.newMemoryAllocationWindowStore();
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-613", "name-867");
        store.save(item);
        AllocationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalAllocationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalAllocationWindowStore store = GlobalAllocationWindowStores.newMemoryGlobalAllocationWindowStore();
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("code-252", "label-172");
        store.save(item);
        GlobalAllocationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

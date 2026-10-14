package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationRecordStore store = AllocationRecordStores.newMemoryAllocationRecordStore();
        AllocationRecord item = AllocationRecords.newAllocationRecord("code-160", "label-287");
        store.save(item);
        AllocationRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

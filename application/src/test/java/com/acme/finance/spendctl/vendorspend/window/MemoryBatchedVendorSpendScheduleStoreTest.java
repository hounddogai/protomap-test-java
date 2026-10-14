package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedVendorSpendScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedVendorSpendScheduleStore store = BatchedVendorSpendScheduleStores.newMemoryBatchedVendorSpendScheduleStore();
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("code-320", "name-193");
        store.save(item);
        BatchedVendorSpendSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

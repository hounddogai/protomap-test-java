package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendScheduleStore store = VendorSpendScheduleStores.newMemoryVendorSpendScheduleStore();
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        store.save(item);
        VendorSpendSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

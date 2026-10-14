package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRenewalScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRenewalScheduleStore store = ManualRenewalScheduleStores.newMemoryManualRenewalScheduleStore();
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("code-122", "label-100");
        store.save(item);
        ManualRenewalSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

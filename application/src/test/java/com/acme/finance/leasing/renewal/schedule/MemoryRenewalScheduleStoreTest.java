package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalScheduleStore store = RenewalScheduleStores.newMemoryRenewalScheduleStore();
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        store.save(item);
        RenewalSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

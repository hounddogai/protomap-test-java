package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedRenewalScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedRenewalScheduleStore store = BatchedRenewalScheduleStores.newMemoryBatchedRenewalScheduleStore();
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("code-486", "name-838");
        store.save(item);
        BatchedRenewalSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

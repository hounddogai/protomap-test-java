package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAllocationScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAllocationScheduleStore store = WeightedAllocationScheduleStores.newMemoryWeightedAllocationScheduleStore();
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("code-416", "name-717");
        store.save(item);
        WeightedAllocationSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

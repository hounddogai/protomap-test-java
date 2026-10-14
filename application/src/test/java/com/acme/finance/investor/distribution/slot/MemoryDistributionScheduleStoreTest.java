package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionScheduleStore store = DistributionScheduleStores.newMemoryDistributionScheduleStore();
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        store.save(item);
        DistributionSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

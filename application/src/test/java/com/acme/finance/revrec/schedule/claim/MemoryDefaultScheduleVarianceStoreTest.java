package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultScheduleVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultScheduleVarianceStore store = DefaultScheduleVarianceStores.newMemoryDefaultScheduleVarianceStore();
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("code-480", "title-549");
        store.save(item);
        DefaultScheduleVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

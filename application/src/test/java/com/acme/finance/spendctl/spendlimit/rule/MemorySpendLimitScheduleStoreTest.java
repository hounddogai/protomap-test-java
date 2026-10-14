package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitScheduleStore store = SpendLimitScheduleStores.newMemorySpendLimitScheduleStore();
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        store.save(item);
        SpendLimitSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

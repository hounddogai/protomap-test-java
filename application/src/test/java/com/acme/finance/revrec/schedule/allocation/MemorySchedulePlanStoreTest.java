package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySchedulePlanStoreTest {
    @Test
    void findsWhatItSaved() {
        SchedulePlanStore store = SchedulePlanStores.newMemorySchedulePlanStore();
        SchedulePlan item = SchedulePlans.newSchedulePlan("code-103", "name-3");
        store.save(item);
        SchedulePlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

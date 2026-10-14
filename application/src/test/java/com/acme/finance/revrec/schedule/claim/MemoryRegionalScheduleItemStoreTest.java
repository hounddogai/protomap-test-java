package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalScheduleItemStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalScheduleItemStore store = RegionalScheduleItemStores.newMemoryRegionalScheduleItemStore();
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        store.save(item);
        RegionalScheduleItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

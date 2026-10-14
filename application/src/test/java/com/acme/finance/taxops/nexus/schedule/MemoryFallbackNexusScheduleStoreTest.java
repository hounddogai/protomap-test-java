package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackNexusScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackNexusScheduleStore store = FallbackNexusScheduleStores.newMemoryFallbackNexusScheduleStore();
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        store.save(item);
        FallbackNexusSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

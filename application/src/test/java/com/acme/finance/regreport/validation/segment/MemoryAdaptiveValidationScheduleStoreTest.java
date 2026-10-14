package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveValidationScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveValidationScheduleStore store = AdaptiveValidationScheduleStores.newMemoryAdaptiveValidationScheduleStore();
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("code-761", "label-315");
        store.save(item);
        AdaptiveValidationSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveFilingScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveFilingScheduleStore store = AdaptiveFilingScheduleStores.newMemoryAdaptiveFilingScheduleStore();
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("code-629", "label-861");
        store.save(item);
        AdaptiveFilingSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledLimitBreachSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledLimitBreachSegmentStore store = ScheduledLimitBreachSegmentStores.newMemoryScheduledLimitBreachSegmentStore();
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("code-697", "name-868");
        store.save(item);
        ScheduledLimitBreachSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

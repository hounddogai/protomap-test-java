package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveSchedulePlanStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveSchedulePlanStore store = AdaptiveSchedulePlanStores.newMemoryAdaptiveSchedulePlanStore();
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        store.save(item);
        AdaptiveSchedulePlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

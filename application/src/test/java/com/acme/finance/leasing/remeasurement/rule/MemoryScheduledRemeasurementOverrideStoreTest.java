package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledRemeasurementOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledRemeasurementOverrideStore store = ScheduledRemeasurementOverrideStores.newMemoryScheduledRemeasurementOverrideStore();
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        store.save(item);
        ScheduledRemeasurementOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingForecastTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingForecastTargetStore store = RollingForecastTargetStores.newMemoryRollingForecastTargetStore();
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        store.save(item);
        RollingForecastTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

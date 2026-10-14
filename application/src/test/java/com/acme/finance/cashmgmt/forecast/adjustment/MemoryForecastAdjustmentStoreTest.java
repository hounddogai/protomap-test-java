package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastAdjustmentStore store = ForecastAdjustmentStores.newMemoryForecastAdjustmentStore();
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("code-890", "label-192");
        store.save(item);
        ForecastAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

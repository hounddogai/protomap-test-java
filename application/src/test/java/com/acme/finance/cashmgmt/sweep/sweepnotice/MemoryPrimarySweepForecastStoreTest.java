package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimarySweepForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimarySweepForecastStore store = PrimarySweepForecastStores.newMemoryPrimarySweepForecastStore();
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        store.save(item);
        PrimarySweepForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

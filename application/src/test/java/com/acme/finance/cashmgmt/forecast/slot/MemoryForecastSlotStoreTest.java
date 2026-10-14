package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastSlotStore store = ForecastSlotStores.newMemoryForecastSlotStore();
        ForecastSlot item = ForecastSlots.newForecastSlot("code-509", "label-622");
        store.save(item);
        ForecastSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

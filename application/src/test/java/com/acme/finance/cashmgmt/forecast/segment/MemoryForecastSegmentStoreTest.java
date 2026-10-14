package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastSegmentStore store = ForecastSegmentStores.newMemoryForecastSegmentStore();
        ForecastSegment item = ForecastSegments.newForecastSegment("code-838", "label-634");
        store.save(item);
        ForecastSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

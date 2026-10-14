package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedForecastSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedForecastSegmentStore store = WeightedForecastSegmentStores.newMemoryWeightedForecastSegmentStore();
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        store.save(item);
        WeightedForecastSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}

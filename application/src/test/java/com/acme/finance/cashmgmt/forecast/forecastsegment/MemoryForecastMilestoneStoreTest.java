package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastMilestoneStore store = ForecastMilestoneStores.newMemoryForecastMilestoneStore();
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        store.save(item);
        ForecastMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
